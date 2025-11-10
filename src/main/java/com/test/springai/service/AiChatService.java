package com.test.springai.service;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

/**
 * <h1>this is AiChatService</h1>
 *
 * @author lxl
 * @since 2025-11-10 15:12
 **/


public class AiChatService {

    @Value("${aliyun.tongyi.apikey}")
    private String apiKey;
    public String chat(String message) {


        return response;
    }
}
