package com.example.demo.service;

import com.example.demo.entity.User;
import com.example.demo.mapper.UserMapper;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UserService {
    private final UserMapper mapper;

    public UserService(UserMapper mapper) { this.mapper = mapper; }

    public Long create(User user) { mapper.insert(user); return user.getId(); }
    public User get(Long id) { return mapper.findById(id); }
    public List<User> list() { return mapper.findAll(); }
    public int update(User user) { return mapper.update(user); }
    public int delete(Long id) { return mapper.deleteById(id); }
}