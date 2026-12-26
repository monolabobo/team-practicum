package com.example.demo.mapper;

import com.example.demo.entity.User;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface UserMapper {
    int insert(User user);
    User findById(Long id);
    List<User> findAll();
    int update(User user);
    int deleteById(Long id);
    User findByUsername(String username);
    List<String> findRolesByUserId(Long userId);
}