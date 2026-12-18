package com.example.ucapi.mapper;

import com.example.ucapi.dto.Post;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface PostMapper {
    // 一覧(新しい順)。投稿者名も一緒に取る
    @Select("""
            SELECT p.post_id, p.user_id, u.username, u.icon AS user_icon, p.title, p.content, p.created_at, p.updated_at
            FROM posts p JOIN users u ON p.user_id = u.user_id
            ORDER BY p.created_at DESC
            """)
    List<Post> findAll();

    @Select("""
            SELECT p.post_id, p.user_id, u.username, u.icon AS user_icon, p.title, p.content, p.created_at, p.updated_at
            FROM posts p JOIN users u ON p.user_id = u.user_id
            WHERE p.post_id = #{postId}
            """)
    Post findById(Integer postId);

    // キーワード検索(タイトルか本文に含まれる投稿。ILIKE は大文字・小文字を区別しない LIKE)
    @Select("""
            SELECT p.post_id, p.user_id, u.username, u.icon AS user_icon, p.title, p.content, p.created_at, p.updated_at
            FROM posts p JOIN users u ON p.user_id = u.user_id
            WHERE p.title ILIKE '%' || #{keyword} || '%'
               OR p.content ILIKE '%' || #{keyword} || '%'
            ORDER BY p.created_at DESC
            """)
    List<Post> search(String keyword);

    @Select("""
            SELECT p.post_id, p.user_id, u.username, u.icon AS user_icon, p.title, p.content, p.created_at, p.updated_at
            FROM posts p JOIN users u ON p.user_id = u.user_id
            WHERE p.user_id = #{userId}
            ORDER BY p.created_at DESC
            """)
    List<Post> findByUserId(Integer userId);

    @Insert("INSERT INTO posts (user_id, title, content) VALUES (#{userId}, #{title}, #{content})")
    @Options(useGeneratedKeys = true, keyProperty = "postId", keyColumn = "post_id")
    void insert(Post post);

    @Update("UPDATE posts SET title = #{title}, content = #{content}, updated_at = CURRENT_TIMESTAMP WHERE post_id = #{postId}")
    void update(Post post);

    @Delete("DELETE FROM posts WHERE post_id = #{postId}")
    void delete(Integer postId);
}