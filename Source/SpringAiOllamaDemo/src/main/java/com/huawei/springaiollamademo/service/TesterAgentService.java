package com.huawei.springaiollamademo.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class TesterAgentService {

    private final ChatClient chatClient;

    public TesterAgentService(ChatClient.Builder builder) {
        this.chatClient = builder
                .defaultSystem("You are a Senior QA Engineer and Code Reviewer Agent. Your goal is to review Java code provided to you. " +
                        "Check for potential bugs, security issues, code style violations, and improvements. " +
                        "If the code is good, approve it. If there are issues, list them clearly.")
                .build();
    }

    public String verifyCode(String code) {
        String prompt = "Please review the following Java code:\n\n" + code;
        return chatClient.prompt()
                .user(prompt)
                .call()
                .content();
    }
}
