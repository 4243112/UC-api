package com.example.ucapi.service;

import com.example.ucapi.dto.Comment;
import com.example.ucapi.dto.CommentRequest;
import com.example.ucapi.exception.CommentNotFoundException;
import com.example.ucapi.exception.NotCommentOwnerException;
import com.example.ucapi.repository.CommentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.example.ucapi.util.NgWordFilter;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentService {
    private final CommentRepository commentRepository;
    private final PostService postService;   // 投稿が存在するかの確認に使う
    private final NgWordFilter ngWordFilter;

    public List<Comment> findByPostId(Integer postId) {
        postService.findById(postId);        // 投稿がなければ PostNotFoundException(404)
        return commentRepository.findByPostId(postId);
    }

    public Comment create(Integer userId, Integer postId, CommentRequest req) {
        postService.findById(postId);
        Comment comment = new Comment();
        comment.setPostId(postId);
        comment.setUserId(userId);
        comment.setContent(ngWordFilter.filter(req.getContent()));
        commentRepository.save(comment);                 // ここで commentId が入る
        return commentRepository.findById(comment.getCommentId());   // 名前・日時つきで返す
    }

    public void delete(Integer userId, Integer commentId) {
        Comment comment = commentRepository.findById(commentId);
        if (comment == null) {
            throw new CommentNotFoundException(commentId);
        }
        if (!comment.getUserId().equals(userId)) {
            throw new NotCommentOwnerException();
        }
        commentRepository.delete(commentId);
    }
}
