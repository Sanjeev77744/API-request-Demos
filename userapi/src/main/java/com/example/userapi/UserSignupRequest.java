package com.example.userapi;

import lombok.Data;

@Data
public class UserSignupRequest {
    private String username;
    private String email;
    private String password;
}