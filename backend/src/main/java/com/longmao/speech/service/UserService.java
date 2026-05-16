package com.longmao.speech.service;

import com.longmao.speech.entity.User;
import com.longmao.speech.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserMapper userMapper;

    public User login(String username, String password) {
        User user = userMapper.findByUsername(username);
        if (user != null) {
            String encodedPassword = org.springframework.util.DigestUtils.md5DigestAsHex(password.getBytes());
            if (user.getPassword().equals(encodedPassword)) {
                user.setPassword(null); // Don't return password
                return user;
            }
        }
        return null; // Login failed
    }

    public boolean register(User user) {
        if (userMapper.findByUsername(user.getUsername()) != null) {
            return false; // User exists
        }
        user.setPassword(org.springframework.util.DigestUtils.md5DigestAsHex(user.getPassword().getBytes()));
        if (user.getNickname() == null) {
            user.setNickname(user.getUsername());
        }
        if (user.getAvatar() == null || user.getAvatar().isEmpty()) {
            user.setAvatar("https://ui-avatars.com/api/?name=" + user.getNickname() + "&background=random");
        }
        userMapper.insert(user);
        return true;
    }

    public User getUserById(Long id) {
        User user = userMapper.findById(id);
        if (user != null) {
            user.setPassword(null);
        }
        return user;
    }
}
