package com.example.blogapi;

import lombok.Data;
import java.time.LocalDateTime;

@Data // Auto-generates getters, setters, toString, etc.
public class BlogPost {
    private long id;
    private String title;
    private String content;
    private String author;
    private LocalDateTime createdAt;
}