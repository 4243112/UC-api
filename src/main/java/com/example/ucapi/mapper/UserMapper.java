package com.example.ucapi.mapper;

import com.example.ucapi.dto.User;
import org.apache.ibatis.annotations.*;

@Mapper
public interface UserMapper {
    @Insert("INSERT INTO users (username, password) VALUES (#{username}, #{password})")
    @Options(useGeneratedKeys = true, keyProperty = "userId", keyColumn = "user_id")
    void insert(User user);

    @Select("SELECT user_id, username, password, created_at FROM users WHERE username = #{username}")
    User findByUsername(String username);
}