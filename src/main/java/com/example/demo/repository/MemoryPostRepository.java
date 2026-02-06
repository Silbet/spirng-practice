package com.example.demo.repository;

import com.example.demo.domain.Post;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Repository;

@Repository
public class MemoryPostRepository {
    private static Map<Long, Post> store = new HashMap<>();
    private static Long sequence = 0L;

    public Post save(Post post) {
        post.setId(++sequence);
        store.put(post.getId(), post);
        return post;
    }

    public List<Post> findAll() {
        return new ArrayList<>(store.values());
    }
}
