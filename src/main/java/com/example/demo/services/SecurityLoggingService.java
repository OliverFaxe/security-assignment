package com.example.demo.services;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class SecurityLoggingService {

    private static final Logger logger = LoggerFactory.getLogger(SecurityLoggingService.class);

    public void logLoginSuccess(String username) {
        logger.info("[SECURITY] User '{}' logged in successfully", username);
    }

    public void logLoginFailure(String username) {
        logger.warn("[SECURITY] Failed login attempt for user '{}'", username);
    }

    public void logLogout(String username) {
        logger.info("[SECURITY] User '{}' logged out", username);
    }
}

