package com.example.ecommerce.dto;

public class AuthResponse {

    private String message;
    private Long customerId;
    private String email;
    private String firstName;

    public AuthResponse(String message, Long customerId, String email, String firstName) {
        this.message = message;
        this.customerId = customerId;
        this.email = email;
        this.firstName = firstName;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
}

