package com.sandy.filterDemo.filter;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.util.ContentCachingResponseWrapper;

import java.io.IOException;

//@Component
public class ResponseBodyEditFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        HttpServletRequest httpServletRequest = (HttpServletRequest) request;
        HttpServletResponse httpServletResponse = (HttpServletResponse) response;

        ContentCachingResponseWrapper wrappedResponse =
                new ContentCachingResponseWrapper(httpServletResponse);

        chain.doFilter(request,wrappedResponse);

        // wrapped Response comes as bytes of array as output stream

        byte[] originalBodyBytes = wrappedResponse.getContentAsByteArray();

        // we need to convert this bytes to string and then to json direct conversion
        // ni hota


        String oringalBodyResponseString = new String(originalBodyBytes);

        // now convert to json

        String modifiedBody =
                """
                        {
                         "OriginalResponse":%s,
                         "appName":"Student Management System"
                        
                        }
                        
                        """.formatted(oringalBodyResponseString);

        wrappedResponse.resetBuffer();

        wrappedResponse.getWriter().write(modifiedBody);
        wrappedResponse.copyBodyToResponse();




    }
}
