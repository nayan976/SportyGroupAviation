package com.sporty.evaluation.configuration.filter;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.MDC;

import java.io.IOException;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * This filter intercepts requests and tracks the number of requests per IP address.
 */
public class SportyAPILimitingFilter implements Filter {

    private static final String REQUEST_UUID_KEY = "requestUUID";
    private final Map<String, AtomicInteger> requestCountsPerIpAddress = new ConcurrentHashMap<>();
    
    // Maximum requests allowed per minute
    private static final int MAX_REQUESTS_PER_MINUTE = 10;

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        try {
            String uuid = UUID.randomUUID().toString();
            MDC.put(REQUEST_UUID_KEY, uuid); // Add UUID to MDC
            HttpServletRequest httpServletRequest = (HttpServletRequest) request;
            HttpServletResponse httpServletResponse = (HttpServletResponse) response;

            String clientIpAddress = httpServletRequest.getRemoteAddr();

            requestCountsPerIpAddress.putIfAbsent(clientIpAddress, new AtomicInteger(0));
            AtomicInteger requestCount = requestCountsPerIpAddress.get(clientIpAddress);

            int requests = requestCount.incrementAndGet();

            // Check if the request limit has been exceeded
            if (requests > MAX_REQUESTS_PER_MINUTE) {
                httpServletResponse.setStatus(429);
                httpServletResponse.getWriter().write("Too many requests. Please try again later.");
                return;
            }

            // Allow the request to proceed
            chain.doFilter(request, response);
        } finally {
            MDC.remove(REQUEST_UUID_KEY); // Clear MDC after request is processed
        }
    }
}
