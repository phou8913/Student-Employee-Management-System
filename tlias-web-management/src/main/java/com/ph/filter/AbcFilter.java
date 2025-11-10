package com.ph.filter;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;

//@WebFilter(urlPatterns = "/emps/*") //Filter all requests
@Slf4j
public class AbcFilter implements Filter{
    //Initialize filter
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        log.info("init......");
        Filter.super.init(filterConfig);
    }

    //After the filter is triggered, the doFilter method will be executed
    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        log.info("doFilter......Before letting it pass");
        filterChain.doFilter(servletRequest,servletResponse); //Pass the request to the next entity in the chain

        log.info("doFilter......After letting it pass");
    }

    //Destroy filter,only execute once
    @Override
    public void destroy() {
        log.info("destroy......");
        Filter.super.destroy();
    }
}
