package com.bajaj.bfhl.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "app.user")
public record UserProperties(
        String fullName,
        String dateOfBirth,
        String email,
        String rollNumber
) {
    public String userId() {
        return fullName.trim().toLowerCase().replaceAll("\\s+", "_") + "_" + dateOfBirth;
    }
}
