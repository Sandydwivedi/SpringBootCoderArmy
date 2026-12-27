package com.sandy.filterDemo.filter;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.UUID;

//@Component
//@Order(2)
public class LoggingFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request,
                         ServletResponse response,
                         FilterChain chain) throws IOException, ServletException {

        // we need to typecast first
        HttpServletRequest httpServletRequest = (HttpServletRequest) request;
        HttpServletResponse httpServletResponse = (HttpServletResponse) response;


       String requestID =  UUID.randomUUID().toString();
       httpServletResponse.setHeader("X-Request-ID",requestID);
       long StartTime = System.currentTimeMillis();


        System.out.println("Incoming Request "+
                httpServletRequest.getMethod() + " "+
                httpServletRequest.getRequestURI());


        chain.doFilter(request, response);


        long duration = System.currentTimeMillis()-StartTime;


        // response aane k baad neeche ka action
        System.out.println("Response comming with "+ httpServletResponse.getStatus());
        System.out.println("API response time "+ duration);


    }
}
