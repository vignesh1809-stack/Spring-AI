package com.example.spring_ai.Filters;

import java.io.IOException;

import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class LoggingFilter  extends OncePerRequestFilter{

    public  void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException,IOException{
        System.out.println("request :"+ request.getContextPath());
        filterChain.doFilter(request, response);
        System.out.println("response :" + response.getStatus());
    }

    
}