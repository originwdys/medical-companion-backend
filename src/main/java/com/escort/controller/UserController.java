package com.escort.controller;

import com.escort.common.Result;
import com.escort.utils.JwtUtil;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/user")
public class UserController {

    @PostMapping("/login")
    public Result<?> login(@RequestParam String code) {
        // 模拟微信登录逻辑，实际应调用微信接口获取 openid
        // 这里假设 code 为 test_code 时登录成功，userId 为 1
        if ("test_code".equals(code)) {
            String token = JwtUtil.generateToken(1L);
            Map<String, Object> data = new HashMap<>();
            data.put("token", token);
            data.put("userId", 1L);
            return Result.success(data);
        }
        return Result.fail("登录失败：无效的 code");
    }
}
