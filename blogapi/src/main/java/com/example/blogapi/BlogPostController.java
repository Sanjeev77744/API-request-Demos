package com.example.blogapi;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/posts")
public class BlogPostController {

    @Autowired
    private BlogService blogService;
    @PostMapping
    public ResponseEntity<BlogPost> createPost(@RequestBody CreatePostRequest request) {
        BlogPost newPost = blogService.createPost(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(newPost);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getPost(@PathVariable long id) {
        BlogPost post = blogService.getPostById(id);
        if (post != null) {
            return ResponseEntity.ok(post);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Post not found with ID: " + id);
        }
    }

    @PatchMapping("/{id}")
    public ResponseEntity<?> updatePost(@PathVariable long id, @RequestBody UpdatePostRequest request) {
        BlogPost updatedPost = blogService.updatePost(id, request);
        if (updatedPost != null) {
            return ResponseEntity.ok(updatedPost);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Post not found with ID: " + id);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletePost(@PathVariable long id) {
        boolean deleted = blogService.deletePost(id);
        if (deleted) {
            return ResponseEntity.noContent().build(); // Standard 204 No Content response
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Post not found with ID: " + id);
        }
    }
}