package com.example.blogapi;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class BlogService {
    private final Map<Long, BlogPost> posts = new ConcurrentHashMap<>();
    private final AtomicLong idCounter = new AtomicLong();
    public BlogPost createPost(CreatePostRequest request) {
        BlogPost newPost = new BlogPost();
        newPost.setId(idCounter.incrementAndGet());
        newPost.setCreatedAt(LocalDateTime.now());
        newPost.setTitle(request.getTitle());
        newPost.setContent(request.getContent());
        newPost.setAuthor(request.getAuthor());

        posts.put(newPost.getId(), newPost);
        return newPost;
    }


    public BlogPost getPostById(long id) {
        return posts.get(id);
    }

    public BlogPost updatePost(long id, UpdatePostRequest request) {
        BlogPost post = posts.get(id);
        if (post == null) {
            return null; // Not found
        }
        if (request.getTitle() != null) {
            post.setTitle(request.getTitle());
        }
        if (request.getContent() != null) {
            post.setContent(request.getContent());
        }

        return post;
    }

    public boolean deletePost(long id) {
        return posts.remove(id) != null;
    }
}