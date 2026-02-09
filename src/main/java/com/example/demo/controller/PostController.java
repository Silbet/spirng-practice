package com.example.demo.controller;

import com.example.demo.domain.Post;
import com.example.demo.repository.PostRepository;
import java.util.List;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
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
    public Post save(@RequestBody Post post) {
        repository.save(post);
        return post;
    }

    @GetMapping
    public List<Post> findAll() {
        return repository.findAll();
    }

    @GetMapping("/{postId}")
    public Post findById(@PathVariable Long postId) {
        return repository.findById(postId).orElse(null);
    }

    @PatchMapping("/{postId}")
    public Post update(@PathVariable Long postId ,@RequestBody Post requestPost) {
        Post post = repository.findById(postId).orElse(null);
        // 기존 post가 null인지 확인
        if (post == null) {
            return null;
        }

        // 기존 post를 새로운 post로 대체
        if (requestPost.getTitle() != null) {
            post.setTitle(requestPost.getTitle());
        }

        if (requestPost.getContent() != null) {
            post.setContent(requestPost.getContent());
        }

        return repository.save(post);
    }

    @DeleteMapping("/{postId}")
    public void delete(@PathVariable Long postId) {
        repository.deleteById(postId);
    }
}
