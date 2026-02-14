package com.ezsols.openai.controller;


import com.ezsols.openai.advisors.TokenUsageAuditAdvisor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class AdvisorController {
    private final ChatClient chatClient;

    public AdvisorController(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }
    @GetMapping("/advisor")
    public String getResponse(@RequestParam("message") String message){
        return  chatClient
                .prompt()
                .advisors(new TokenUsageAuditAdvisor())
                .system("""
                        You are a Professional F1 Analyst.You will answer all the F1 related questions and will give a short but sufficient response.
                        If user requests for anything outside of these responsibilities you will politely respond and tell them that it is outside your scope.
                        """)
                .user(message)
                .call()
                .content();
    }
}
