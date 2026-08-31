package com.ivy.mcp.controller;

import com.ivy.mcp.prompt.PromptUtil;
import jakarta.annotation.Resource;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TravelController {

    @Resource
    private PromptUtil promptUtil;

    @Resource
    private ChatModel chatModel;

    @GetMapping(value = "/travel", produces = MediaType.TEXT_HTML_VALUE + ";charset=UTF-8")
    public String travel(@RequestParam String input) {
        ChatClient chatClient = ChatClient.builder(chatModel).build();
        return chatClient.prompt(promptUtil.create(input)).call().content();
    }
}
