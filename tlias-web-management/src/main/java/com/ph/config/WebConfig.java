package com.ph.config;

import com.ph.interceptor.DemoInterceptor;
import com.ph.interceptor.TokenInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

// Web configuration class
@Configuration
public class WebConfig implements WebMvcConfigurer {

//    @Autowired
//    private DemoInterceptor demoInterceptor;

//    @Autowired
//    private TokenInterceptor tokenInterceptor;

//    @Override
//    public void addInterceptors(InterceptorRegistry registry) {
//        registry.addInterceptor(demoInterceptor)
//                .addPathPatterns("/**");   //Intercept all requests
//                .excludePathPatterns("/login"); //Exclude login requests from interception


//        registry.addInterceptor(tokenInterceptor)
//                .addPathPatterns("/**")   //Intercept all requests
//                .excludePathPatterns("/login"); //Exclude login requests from interception


//    }
}
