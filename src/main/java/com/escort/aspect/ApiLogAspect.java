package com.escort.aspect;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.util.HashMap;
import java.util.Map;

@Aspect
@Component
@Slf4j
public class ApiLogAspect {

    @Autowired
    private ObjectMapper objectMapper;

    @Around("within(com.escort.controller..*)")
    public Object around(ProceedingJoinPoint joinPoint) throws Throwable {
        ServletRequestAttributes attrs = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        HttpServletRequest request = attrs == null ? null : attrs.getRequest();

        String method = request == null ? "-" : request.getMethod();
        String uri = request == null ? "-" : request.getRequestURI();
        String query = request == null ? null : request.getQueryString();

        long start = System.currentTimeMillis();
        Object result;
        try {
            result = joinPoint.proceed();
        } finally {
            long costMs = System.currentTimeMillis() - start;
            if (!uri.startsWith("/v3/api-docs") && !uri.startsWith("/swagger-ui")) {
                Map<String, Object> payload = new HashMap<>();
                payload.put("method", method);
                payload.put("uri", uri);
                if (query != null && !query.isBlank()) {
                    payload.put("query", query);
                }
                payload.put("costMs", costMs);
                log.info(objectMapper.writeValueAsString(payload));
            }
        }
        return result;
    }
}
