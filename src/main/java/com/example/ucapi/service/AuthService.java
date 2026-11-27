package com.example.ucapi.service;

import com.example.ucapi.auth.JwtService;
import com.example.ucapi.dto.LoginResponse;
import com.example.ucapi.dto.User;
import com.example.ucapi.exception.UserAlreadyExistsException;
import com.example.ucapi.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public void register(String username, String rawPassword) {
        if (userRepository.findByUsername(username) != null) {
            throw new UserAlreadyExistsException("そのユーザー名は使われています");
        }
        User user = new User();
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(rawPassword));
        userRepository.save(user);
    }

    // ユーザー名とパスワードを確認して、正しければトークンを返す
    // 間違っていると BadCredentialsException が投げられ、GlobalExceptionHandler で 401 になる
    public LoginResponse login(String username, String rawPassword) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(username, rawPassword));
        String token = jwtService.generateToken(username);
        return new LoginResponse(token, "Bearer", jwtService.getExpirationMs());
    }
}
