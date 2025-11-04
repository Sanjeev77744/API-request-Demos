package com.example.blogapi;

import lombok.Data;

@Data
public class UpdatePostRequest {
    private String title;
    private String content;
}