package com.example.demo.controller;

import com.example.demo.entity.User;
import com.example.demo.mapper.UserMapper;
import com.example.demo.security.JwtUtil;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthController(UserMapper userMapper, PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
        this.userMapper = userMapper;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/register")
    public Long register(@RequestBody User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userMapper.insert(user);
        return user.getId();
    }

    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody User loginReq) {
        User user = userMapper.findByUsername(loginReq.getUsername());
        if (user == null || !passwordEncoder.matches(loginReq.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid username or password");
        }
        List<String> roles = userMapper.findRolesByUserId(user.getId());
        if (roles.isEmpty()) roles = List.of("ROLE_USER");
        String token = jwtUtil.generateToken(user.getUsername(), roles);
        return Map.of("token", token, "roles", roles);
    }
}