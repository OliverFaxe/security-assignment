package com.example.demo.handlers;

import com.example.demo.services.SecurityLoggingService;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.logout.LogoutSuccessHandler;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class CustomLogoutSuccessHandler implements LogoutSuccessHandler {

    private final SecurityLoggingService loggingService;

    public CustomLogoutSuccessHandler(SecurityLoggingService loggingService) {
        this.loggingService = loggingService;
    }

    @Override
    public void onLogoutSuccess(HttpServletRequest request,
                                HttpServletResponse response,
                                Authentication authentication) throws IOException {
        if (authentication != null) {
            String username = authentication.getName();
            loggingService.logLogout(username);
        }
        response.sendRedirect("/login?logout"); // redirect till login-sida
    }
}
