package com.ph.interceptor;

import com.ph.utils.JwtUtils;
import jakarta.servlet.Filter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

//Token Interceptor

@Slf4j
@Component
public class TokenInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
//        //1. Get request path
//        String requestURI =request.getRequestURI();// Get the request path
//
//        //2. Check if the path is login request,if it contains "login", it is a login request, let it pass directly
//        if(requestURI.contains("/login")){
//            log.info("Login request, let it pass directly");
//            return true;
//        }

        //3. Get token from request header
        String token=request.getHeader("token");

        //4. Check if the token exists, if it does not, return error response(401)
        if(token==null||token.isEmpty()){
            log.info("Token does not exist, return 401");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED); //401 Unauthorized
            return false;
        }

        //5. If the token exists, validate the token
        try {
            JwtUtils.parseToken(token);
        } catch (Exception e) {
            log.info("Token does is invalid, return 401");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED); //401 Unauthorized
            return false;
        }

        //6. If the token is valid, let it pass.
        log.info("Token is valid, let it pass");
        return true;
    }


}
