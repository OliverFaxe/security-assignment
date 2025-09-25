package com.example.demo.handlers;

import com.example.demo.services.SecurityLoggingService;
import org.springframework.context.ApplicationListener;
import org.springframework.context.event.EventListener;
import org.springframework.security.authentication.event.AuthenticationSuccessEvent;
import org.springframework.security.authentication.event.AuthenticationFailureBadCredentialsEvent;
import org.springframework.stereotype.Component;

@Component
public class SecurityEventListener {

    private final SecurityLoggingService loggingService;

    public SecurityEventListener(SecurityLoggingService loggingService) {
        this.loggingService = loggingService;
    }

    @EventListener
    public void onLoginSuccess(AuthenticationSuccessEvent event) {
        String username = event.getAuthentication().getName();
        loggingService.logLoginSuccess(username);
    }

    @EventListener
    public void onLoginFailure(AuthenticationFailureBadCredentialsEvent event) {
        String username = (String) event.getAuthentication().getPrincipal();
        loggingService.logLoginFailure(username);
    }
}

