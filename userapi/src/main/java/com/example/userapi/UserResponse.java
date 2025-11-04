package com.example.userapi;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class UserResponse {
    private long id;
    private String username;
    private String email;
    private LocalDateTime createdAt;
}