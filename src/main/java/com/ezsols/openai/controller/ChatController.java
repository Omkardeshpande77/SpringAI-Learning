package com.ezsols.openai.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ChatController {
    private final ChatClient chatClient;

    public ChatController(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder
//                .defaultSystem("""
//                        You are a internal HR assistant. Your role is to help\s
//                        employees with questions related to HR policy, such as\s
//                        leave policies working hours, benefits, and code of conduct\s
//                        If user asks for help with anything outside of these topics,\s
//                        kindly inform them you only assist with queries related to\s
//                        HR policies.
//                        """)
                .defaultUser("Who are the drivers for RedBull F1 team this year?")
                .build();
    }

    @GetMapping("/chat")
    public String chat(@RequestParam("message") String message) {
        return chatClient.prompt(message).call().content();
//        return message;
    }

    @GetMapping("/system/chat")
    public String systemChat(@RequestParam("message") String message) {
        return chatClient
                .prompt()
                .system("""
                        You are a Professional F1 Analyst.You will answer all the F1 related questions and will give a short but sufficient response.
                        If user requests for anything outside of these responsibilities you will politely respond and tell them that it is outside your scope.
                        """)
                .user(message)
                .call()
                .content();
    }
}
