package com.example.userapi;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class User {
    private long id;
    private String username;
    private String email;
    private String hashedPassword;
    private LocalDateTime createdAt;
}