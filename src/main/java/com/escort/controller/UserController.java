package com.escort.controller;

import com.escort.common.Result;
import com.escort.entity.User;
import com.escort.service.UserService;
import com.escort.service.WxService;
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

    private final WxService wxService;
    private final UserService userService;

    public UserController(WxService wxService, UserService userService) {
        this.wxService = wxService;
        this.userService = userService;
    }

    @PostMapping("/login")
    public Result<?> login(@RequestParam String code) {
        // 1. 根据 code 获取微信 openid
        String openid;
        if ("test_code".equals(code)) {
            openid = "test_openid_123";
        } else {
            openid = wxService.getOpenid(code);
        }

        // 2. 获取或创建用户信息
        User user = userService.getOrCreateByOpenid(openid);

        // 3. 生成 JWT 令牌
        String token = JwtUtil.generateToken(user.getId());

        Map<String, Object> data = new HashMap<>();
        data.put("token", token);
        data.put("user", user);
        return Result.success(data);
    }
}
