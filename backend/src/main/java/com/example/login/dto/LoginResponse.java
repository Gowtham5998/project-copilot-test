package com.example.login.dto;

public class LoginResponse {
    private boolean success;
    private String token;
    private String email;

    public LoginResponse() {
    }

    public LoginResponse(boolean success, String token, String email) {
        this.success = success;
        this.token = token;
        this.email = email;
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
