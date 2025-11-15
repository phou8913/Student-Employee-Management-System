package com.ph.filter;

import com.ph.utils.CurrentHolder;
import com.ph.utils.JwtUtils;
import io.jsonwebtoken.Claims;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.apache.juli.logging.Log;

import java.io.IOException;
@Slf4j
@WebFilter(urlPatterns = "/*")
public class TokenFilter implements Filter {
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        Filter.super.init(filterConfig);
    }

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest) servletRequest;
        HttpServletResponse response = (HttpServletResponse) servletResponse;
        //1. Get request path
      String requestURI =request.getRequestURI();// Get the request path

        //2. Check if the path is login request,if it contains "login", it is a login request, let it pass directly
        if(requestURI.contains("/login")){
            log.info("Login request, let it pass directly");
            filterChain.doFilter(request,response);
            return;
        }

        //3. Get token from request header
        String token=request.getHeader("token");

        //4. Check if the token exists, if it does not, return error response(401)
        if(token==null||token.isEmpty()){
            log.info("Token does not exist, return 401");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED); //401 Unauthorized
            return;
        }

        //5. If the token exists, validate the token
        try {
            Claims claims = JwtUtils.parseToken(token);
            Integer empIp = Integer.valueOf(claims.get("id").toString());
            CurrentHolder.setCurrentId(empIp);
            log.info("Currently logged-in employee id: {}, store it in ThreadLocal",empIp);
        } catch (Exception e) {
            log.info("Token does not exist, return 401");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED); //401 Unauthorized
            return;
        }

        //6. If the token is valid, let it pass.
        log.info("Token is valid, let it pass");
        filterChain.doFilter(request,response);



    }

    @Override
    public void destroy() {
        CurrentHolder.remove();
    }
}
