package com.longmao.speech.controller;

import com.longmao.speech.common.Result;
import com.longmao.speech.entity.User;
import com.longmao.speech.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserService userService;

    @PostMapping("/login")
    public Result<User> login(@RequestBody User loginReq) {
        User user = userService.login(loginReq.getUsername(), loginReq.getPassword());
        if (user != null) {
            return Result.success(user);
        }
        return Result.error("用户名或密码错误");
    }

    @PostMapping("/register")
    public Result<String> register(@RequestBody User user) {
        if (userService.register(user)) {
            return Result.success("Registration successful");
        }
        return Result.error("用户名已存在");
    }
}
