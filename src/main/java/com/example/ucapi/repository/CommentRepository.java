package com.example.ucapi.repository;

import com.example.ucapi.dto.Comment;
import com.example.ucapi.mapper.CommentMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class CommentRepository {
    private final CommentMapper commentMapper;

    public List<Comment> findByPostId(Integer postId) { return commentMapper.findByPostId(postId); }
    public Comment findById(Integer commentId) { return commentMapper.findById(commentId); }
    public void save(Comment comment) { commentMapper.insert(comment); }
    public void delete(Integer commentId) { commentMapper.delete(commentId); }
}
