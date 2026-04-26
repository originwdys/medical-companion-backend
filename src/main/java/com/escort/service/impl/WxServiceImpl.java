package com.escort.service.impl;

import com.escort.enums.ResultCodeEnum;
import com.escort.exception.BizException;
import com.escort.service.WxService;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@Service
public class WxServiceImpl implements WxService {

    @Autowired
    private RestTemplate restTemplate;
    @Autowired
    private ObjectMapper objectMapper;

    @Value("${wx.miniapp.appid}")
    private String appid;
    @Value("${wx.miniapp.secret}")
    private String secret;

    public WxServiceImpl(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @Override
    public String getOpenid(String code) {
        // 微信 code2Session 接口
        String url = "https://api.weixin.qq.com/sns/jscode2session?appid={appid}&secret={secret}&js_code={code}&grant_type=authorization_code";

        Map<String, String> vars = new HashMap<>();
        vars.put("appid", appid);
        vars.put("secret", secret);
        vars.put("code", code);

        try {
            String response = restTemplate.getForObject(url, String.class, vars);
            JsonNode node = objectMapper.readTree(response);
            if (node.has("openid")) {
                return node.get("openid").asText();
            } else {
                throw new BizException(ResultCodeEnum.BIZ_ERROR, "微信登录失败: " + response);
            }
        } catch (Exception e) {
            throw new BizException(ResultCodeEnum.SYSTEM_ERROR, "微信接口调用异常: " + e.getMessage());
        }
    }
}
