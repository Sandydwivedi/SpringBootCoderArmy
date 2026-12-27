package com.sandy.filterDemo.Interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

@Component
public class LoggingInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler){

//
//        if(handler instanceof HandlerMethod){
//            HandlerMethod method = (HandlerMethod) handler;
//            String methodName =   method.getMethod().getName();
//            String controllerName  = method.getBeanType().getName();
//
//
//            System.out.println("Pre Handler is called");
//            System.out.println("Controller name is" + " :" + controllerName);
//            System.out.println("Method name is" +" :"+methodName);
//
//        }


        // Actual Logging

        System.out.println("---------HTTP method incoming logs ------------");
        System.out.println("HTTP method "+request.getMethod());
        System.out.println("Request URI "+request.getRequestURI());
        System.out.println("Request Params "+ request.getQueryString());
        System.out.println("Client IP "+request.getRemoteAddr());
        System.out.println("Token Header "+request.getHeader("token"));


        if(handler instanceof HandlerMethod){
            HandlerMethod method = (HandlerMethod) handler;
            String methodName =   method.getMethod().getName();
            String controllerName  = method.getBeanType().getName();

            System.out.println("Controller name is" + " :" + controllerName);
            System.out.println("Method name is" +" :"+methodName);

        }


        // request aage bejho

        return true;

    }



    @Override
   public void postHandle(HttpServletRequest request,
                    HttpServletResponse response,
                    Object handler,
                    ModelAndView modelAndView) throws Exception {

        // if we want to return view we can use this modelAndView jsp format me


        System.out.println("post Handler is called");

    }

    @Override
    public void afterCompletion(
            HttpServletRequest request,
            HttpServletResponse response,
            Object handler,
            Exception ex) throws Exception {

        System.out.println("After completion is called");

        if(ex!=null){
            System.out.println(ex.getMessage());

        }

        else {
            System.out.println("Response Status "+response.getStatus());
        }

    }
}
