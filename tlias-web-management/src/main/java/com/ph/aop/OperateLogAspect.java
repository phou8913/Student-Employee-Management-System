package com.ph.aop;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.ph.mapper.OperateLogMapper;
import com.ph.pojo.OperateLog;
import com.ph.utils.CurrentHolder;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.Signature;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * 记录增删改接口操作日志的切面
 */
@Aspect
@Component
@Slf4j
@RequiredArgsConstructor
public class OperateLogAspect {

    //Construction injection
    private final OperateLogMapper operateLogMapper;

    // 用来把参数、返回值转成 JSON 字符串
    private final ObjectMapper objectMapper = new ObjectMapper();

    /**
     * 切点：
     *  1. com.ph.controller..*(..) 表示 controller 包及子包下所有方法
     *  2. 只拦截 标了 PostMapping/PutMapping/DeleteMapping/PatchMapping 的方法（基本就是增删改）
     */
    @Pointcut("execution(* com.ph.controller..*(..)) && " +
            "(@annotation(org.springframework.web.bind.annotation.PostMapping) " +
            " || @annotation(org.springframework.web.bind.annotation.PutMapping) " +
            " || @annotation(org.springframework.web.bind.annotation.DeleteMapping) " +
            " || @annotation(org.springframework.web.bind.annotation.PatchMapping))")
    public void operateLogPointcut() {
        // 空方法，只是定义切点
    }

    /**
     * 环绕通知：在目标方法前后执行
     */
    @Around("@annotation(com.ph.anno.Log)")
    public Object recordOperateLog(ProceedingJoinPoint pjp) throws Throwable {
        // 1. 记录方法开始时间
        long begin = System.currentTimeMillis();

        // 2. 执行目标方法（真正的业务逻辑）
        Object result = pjp.proceed();

        // 3. 记录结束时间，计算耗时
        long end = System.currentTimeMillis();
        long costTime = end - begin;

        // 4. 采集方法相关信息
        Signature signature = pjp.getSignature();
        String className = signature.getDeclaringTypeName(); // 目标类全类名
        String methodName = signature.getName();             // 方法名

        // 方法参数
        Object[] args = pjp.getArgs();
        String methodParams = convertArgs(args);

        // 返回值
        String returnValue = convertToJsonSafely(result);

        // 5. 组装 OperateLog 对象
        OperateLog logRecord = new OperateLog();
        logRecord.setOperateEmpId(getCurrentEmpId());   // 操作人ID（你自己实现）
        logRecord.setOperateTime(LocalDateTime.now());  // 操作时间
        logRecord.setClassName(pjp.getTarget().getClass().getName());              // 类名
        logRecord.setMethodName(methodName);            // 方法名
        logRecord.setMethodParams(truncate(methodParams, 2000)); // 参数（防止超长）
        logRecord.setReturnValue(truncate(returnValue, 2000));   // 返回值（防止超长）
        logRecord.setCostTime(costTime);                // 耗时 ms

        // 6. 落库
        operateLogMapper.insert(logRecord);

        log.info("操作日志已记录：{}#{}，耗时 {} ms", className, methodName, costTime);

        // 7. 记得把原方法的返回值返回给调用方
        return result;
    }

    /**
     * 获取当前登录员工 ID
     * 这里根据你自己的项目来实现：
     *   - 如果你是 Session：  从 HttpSession 里拿
     *   - 如果你是 ThreadLocal：从 ThreadLocal 里拿
     *   - 如果你是 JWT：       从解析出来的用户信息里拿
     */
    private Integer getCurrentEmpId() {
        // TODO: 换成你自己项目的获取方式
        // 示例（伪代码）：
        // return BaseContext.getCurrentId(); // 类似黑马苍穹外卖那种写法
        return CurrentHolder.getCurrentId();
    }

    /**
     * 把对象安全地转成 JSON 字符串（转换失败就返回 toString）
     */
    private String convertToJsonSafely(Object obj) {
        if (obj == null) {
            return "null";
        }
        try {
            return objectMapper.writeValueAsString(obj);
        } catch (JsonProcessingException e) {
            log.warn("JSON 序列化失败，使用 toString()", e);
            return obj.toString();
        }
    }
    private String convertArgs(Object[] args) {
        if (args == null) return "[]";

        List<String> list = new ArrayList<>();
        for (Object arg : args) {
            list.add(convertToJsonSafely(arg));
        }
        return list.toString(); // 变成 ["{...}", "{...}"]
    }


    /**
     * 截断字符串，避免超过 varchar(2000) 导致报错
     */
    private String truncate(String str, int maxLength) {
        if (str == null) {
            return null;
        }
        if (str.length() <= maxLength) {
            return str;
        }
        return str.substring(0, maxLength);
    }
}
