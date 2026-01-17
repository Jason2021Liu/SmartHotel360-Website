package com.huawei.springaiollamademo.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class CoderAgentService {

    private final ChatClient chatClient;

    public CoderAgentService(ChatClient.Builder builder) {
        this.chatClient = builder
                .defaultSystem("You are a Senior Java Developer Agent. Your goal is to generate high-quality, production-ready Java code based on user requirements. Provide only the code, or the code wrapped in markdown blocks. Do not include conversational filler unless necessary for clarification.")
                .build();
    }

    public String generateCode(String requirement) {
        return chatClient.prompt()
                .user(requirement)
                .call()
                .content();
    }
}
