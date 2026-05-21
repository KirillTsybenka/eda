package com.bank.account.web;

import com.bank.account.config.InternalTokenProperties;
import com.bank.common.InternalHeaders;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class InternalTokenInterceptor implements HandlerInterceptor {

    private final InternalTokenProperties properties;

    public InternalTokenInterceptor(InternalTokenProperties properties) {
        this.properties = properties;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String token = request.getHeader(InternalHeaders.INTERNAL_TOKEN);
        if (properties.getToken().equals(token)) {
            return true;
        }
        response.sendError(HttpStatus.FORBIDDEN.value(), "Invalid internal token");
        return false;
    }
}
