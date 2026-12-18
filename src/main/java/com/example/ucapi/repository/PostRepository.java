package com.example.ucapi.repository;

import com.example.ucapi.dto.Post;
import com.example.ucapi.mapper.PostMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class PostRepository {
    private final PostMapper postMapper;

    public List<Post> findAll() { return postMapper.findAll(); }
    public Post findById(Integer postId) { return postMapper.findById(postId); }
    public void save(Post post) { postMapper.insert(post); }
    public void update(Post post) { postMapper.update(post); }
    public void delete(Integer postId) { postMapper.delete(postId); }
    public List<Post> search(String keyword) { return postMapper.search(keyword); }
    public List<Post> findByUserId(Integer userId) { return postMapper.findByUserId(userId); }
}
