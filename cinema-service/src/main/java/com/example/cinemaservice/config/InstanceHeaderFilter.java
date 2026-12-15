package com.example.cinemaservice.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.net.InetAddress;

/**
 * Adds instance identity header and logs handled requests for LoadBalancer verification.
 */
@Component
public class InstanceHeaderFilter extends OncePerRequestFilter {

    private static final Logger log = LoggerFactory.getLogger(InstanceHeaderFilter.class);

    @Value("${server.port:8081}")
    private String serverPort;

    private String resolveInstanceId() {
        try {
            return InetAddress.getLocalHost().getHostName() + ":" + serverPort;
        } catch (Exception ex) {
            return "unknown:" + serverPort;
        }
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain) throws ServletException, IOException {
        String instanceId = resolveInstanceId();
        response.setHeader("X-Instance-Id", instanceId);
        if (request.getRequestURI().startsWith("/api/")) {
            log.info("[cinema-service instance={}] {} {}", instanceId, request.getMethod(), request.getRequestURI());
        }
        filterChain.doFilter(request, response);
    }
}
