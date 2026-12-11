package com.example.ucapi.service;

import com.example.ucapi.dto.Post;
import com.example.ucapi.dto.PostRequest;
import com.example.ucapi.exception.NotPostOwnerException;
import com.example.ucapi.exception.PostNotFoundException;
import com.example.ucapi.repository.PostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.example.ucapi.util.NgWordFilter;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PostService {
    private final PostRepository postRepository;
    private final NgWordFilter ngWordFilter;

    // keyword が空なら全件、入っていれば検索
    public List<Post> findAll(String keyword) {
        if (keyword == null || keyword.isBlank()) {
            return postRepository.findAll();
        }
        return postRepository.search(keyword.trim());
    }

    public Post findById(Integer postId) {
        Post post = postRepository.findById(postId);
        if (post == null) {
            throw new PostNotFoundException(postId);
        }
        return post;
    }

    public Post create(Integer userId, PostRequest req) {
        Post post = new Post();
        post.setUserId(userId);
        post.setTitle(ngWordFilter.filter(req.getTitle()));
        post.setContent(ngWordFilter.filter(req.getContent()));
        postRepository.save(post);              // ここで post.postId に採番された値が入る
        return findById(post.getPostId());      // 投稿者名や日時を含めて返す
    }

    public Post update(Integer userId, Integer postId, PostRequest req) {
        Post post = findOwnPost(userId, postId);
        post.setTitle(ngWordFilter.filter(req.getTitle()));
        post.setContent(ngWordFilter.filter(req.getContent()));
        postRepository.update(post);
        return findById(postId);
    }

    public void delete(Integer userId, Integer postId) {
        findOwnPost(userId, postId);
        postRepository.delete(postId);
    }

    // 投稿が存在し、かつ本人の投稿かをチェックする
    private Post findOwnPost(Integer userId, Integer postId) {
        Post post = findById(postId);
        if (!post.getUserId().equals(userId)) {
            throw new NotPostOwnerException();
        }
        return post;
    }
}
