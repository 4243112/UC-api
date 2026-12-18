package com.example.ucapi.service;

import com.example.ucapi.auth.JwtService;
import com.example.ucapi.dto.LoginResponse;
import com.example.ucapi.dto.Post;
import com.example.ucapi.exception.UserAlreadyExistsException;
import com.example.ucapi.repository.PostRepository;
import com.example.ucapi.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final PostRepository postRepository;
    private final JwtService jwtService;

    // 自分の投稿一覧
    public List<Post> findMyPosts(Integer userId) {
        return postRepository.findByUserId(userId);
    }

    // 名前の変更。トークンの中身はユーザー名なので、変えたら新しいトークンを返す
    public LoginResponse changeUsername(Integer userId, String currentName, String newName) {
        String name = newName.trim();
        if (!name.equals(currentName) && userRepository.findByUsername(name) != null) {
            throw new UserAlreadyExistsException("そのユーザー名は使われています");
        }
        userRepository.updateUsername(userId, name);
        String token = jwtService.generateToken(name);
        return new LoginResponse(token, "Bearer", jwtService.getExpirationMs());
    }

    // アイコン画像の変更(null なら削除)
    public void changeIcon(Integer userId, String icon) {
        userRepository.updateIcon(userId, icon);
    }
}