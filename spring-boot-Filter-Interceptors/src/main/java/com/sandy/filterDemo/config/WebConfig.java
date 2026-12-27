package com.sandy.filterDemo.config;

import com.sandy.filterDemo.Interceptor.AuthenticationInterceptor;
import com.sandy.filterDemo.Interceptor.AuthorizationInterceptor;
import com.sandy.filterDemo.Interceptor.LoggingInterceptor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    public LoggingInterceptor loggingInterceptor;
    public AuthenticationInterceptor authenticationInterceptor;
    public AuthorizationInterceptor authorizationInterceptor;


    public WebConfig(LoggingInterceptor loggingInterceptor,
                     AuthorizationInterceptor authorizationInterceptor,
                     AuthenticationInterceptor authenticationInterceptor ){
        this.loggingInterceptor = loggingInterceptor;
        this.authenticationInterceptor = authenticationInterceptor;
        this.authorizationInterceptor = authorizationInterceptor;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(loggingInterceptor).
                addPathPatterns("/api/**").
                excludePathPatterns("/admin/*")
                .order(3);

        registry.addInterceptor(authenticationInterceptor).
                addPathPatterns("/api/**").
                excludePathPatterns("/api/auth/login","/api/public/*")
                .order(1);


        registry.addInterceptor(authorizationInterceptor).
                addPathPatterns("/api/**").
                excludePathPatterns("/api/admin/*")
                .order(2);


    }





}
