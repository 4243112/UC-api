package com.example.ucapi.mapper;

import com.example.ucapi.dto.User;
import org.apache.ibatis.annotations.*;

@Mapper
public interface UserMapper {
    @Insert("INSERT INTO users (username, password) VALUES (#{username}, #{password})")
    @Options(useGeneratedKeys = true, keyProperty = "userId", keyColumn = "user_id")
    void insert(User user);

    @Select("SELECT user_id, username, password, icon, created_at FROM users WHERE username = #{username}")
    User findByUsername(String username);

    // 名前の変更
    @Update("UPDATE users SET username = #{username} WHERE user_id = #{userId}")
    void updateUsername(@Param("userId") Integer userId, @Param("username") String username);

    // アイコン画像の変更(null を入れると削除)
    @Update("UPDATE users SET icon = #{icon} WHERE user_id = #{userId}")
    void updateIcon(@Param("userId") Integer userId, @Param("icon") String icon);
}