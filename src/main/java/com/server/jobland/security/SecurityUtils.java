package com.server.jobland.security;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component
public class SecurityUtils {
    public JoblandPrincipal getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null && authentication.getPrincipal() instanceof JoblandPrincipal) {
            return (JoblandPrincipal) authentication.getPrincipal();
        }
        return null;
    }

    // Check if the user logged in or not...
    public boolean isLoggedIn() {
        return getCurrentUser() != null;
    }

}
