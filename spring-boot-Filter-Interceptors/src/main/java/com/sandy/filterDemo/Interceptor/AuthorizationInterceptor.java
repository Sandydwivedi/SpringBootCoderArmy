package com.sandy.filterDemo.Interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.io.IOException;


@Component
public class AuthorizationInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) throws IOException {

        String Role = request.getHeader("ROLE");

      if(Role!=null && Role.equalsIgnoreCase("ADMIN")){

          return true;
        }

      else if(Role !=null && Role.equalsIgnoreCase("User")){

            if(request.getMethod().equalsIgnoreCase("GET")){

                return true;
            }
          response.setStatus(HttpServletResponse.SC_FORBIDDEN);
          response.getWriter().write("Access Denied");
          return false;
        }

       if(Role !=null && Role.equalsIgnoreCase("Manager")){

           if(request.getMethod().equalsIgnoreCase("GET") ||
                   request.getMethod().equalsIgnoreCase("Post") ||
                   request.getMethod().equalsIgnoreCase("PUT")
           )
           {
               return true;
           }
           response.setStatus(HttpServletResponse.SC_FORBIDDEN);
           response.getWriter().write("Access Denied");
           return false;


       }

        if (Role == null || Role.isBlank()) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().write("Role is missing");
            return false;
        }

        response.setStatus(HttpServletResponse.SC_FORBIDDEN);
        response.getWriter().write("Invalid Role");

        return false;


    }

    @Override
    public void afterCompletion(
            HttpServletRequest request,
            HttpServletResponse response,
            Object handler,
            Exception ex) throws Exception {



    }


}
