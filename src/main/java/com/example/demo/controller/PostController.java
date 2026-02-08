package com.example.demo.controller;

import com.example.demo.domain.Post;
import com.example.demo.repository.MemoryPostRepository;
import com.example.demo.repository.PostRepository;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/posts")
public class PostController {
    private final PostRepository repository;

    public PostController(PostRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public String save(@RequestBody Post post) {
        repository.save(post);
        return "DB 저장 성공";
    }

    @GetMapping
    public List<Post> findAll() {
        return repository.findAll();
    }

    @GetMapping("/{postId}")
    public Post findById(@PathVariable Long postId) {
        return repository.findById(postId).orElse(null);
    }


}
