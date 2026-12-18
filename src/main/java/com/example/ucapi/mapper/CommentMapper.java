package com.example.ucapi.mapper;

import com.example.ucapi.dto.Comment;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface CommentMapper {
    // ある投稿のコメント一覧(古い順 = 会話の流れ順)
    @Select("""
            SELECT c.comment_id, c.post_id, c.user_id, u.username, u.icon AS user_icon, c.content, c.created_at
            FROM comments c JOIN users u ON c.user_id = u.user_id
            WHERE c.post_id = #{postId}
            ORDER BY c.created_at ASC, c.comment_id ASC
            """)
    List<Comment> findByPostId(Integer postId);

    @Select("""
            SELECT c.comment_id, c.post_id, c.user_id, u.username, u.icon AS user_icon, c.content, c.created_at
            FROM comments c JOIN users u ON c.user_id = u.user_id
            WHERE c.comment_id = #{commentId}
            """)
    Comment findById(Integer commentId);

    @Insert("INSERT INTO comments (post_id, user_id, content) VALUES (#{postId}, #{userId}, #{content})")
    @Options(useGeneratedKeys = true, keyProperty = "commentId", keyColumn = "comment_id")
    void insert(Comment comment);

    @Delete("DELETE FROM comments WHERE comment_id = #{commentId}")
    void delete(Integer commentId);
}
