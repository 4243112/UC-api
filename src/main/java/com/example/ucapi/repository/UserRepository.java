package com.example.ucapi.repository;

import com.example.ucapi.dto.User;
import com.example.ucapi.mapper.UserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class UserRepository {
    private final UserMapper userMapper;

    public void save(User user) { userMapper.insert(user); }
    public User findByUsername(String username) { return userMapper.findByUsername(username); }

    public void updateUsername(Integer userId, String username) { userMapper.updateUsername(userId, username); }
    public void updateIcon(Integer userId, String icon) { userMapper.updateIcon(userId, icon); }
}