package com.example.FiltersAndInterceptors.Filters;

import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import javax.servlet.*;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@Order(Ordered.HIGHEST_PRECEDENCE)
@Component
public class Filter1 implements Filter {
    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {

        Long start = System.currentTimeMillis();


        HttpServletRequest request = (HttpServletRequest) servletRequest;
        HttpServletResponse response = (HttpServletResponse) servletResponse;

        System.out.println("Filter 1 Incoming");

        System.out.println("Cookies "+request.getCookies());
//        System.out.println("Headers "+ request.getHeader());


        filterChain.doFilter(request, response);
//        doFilter(request, response, filterChain);

        Long timeTaken = System.currentTimeMillis() - start;
        System.out.println("Filter 1 Outgoing");
        System.out.println("Time taken: " + timeTaken);

    }
}
