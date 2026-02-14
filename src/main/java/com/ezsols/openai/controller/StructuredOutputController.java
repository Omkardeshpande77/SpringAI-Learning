package com.ezsols.openai.controller;

import com.ezsols.openai.model.TeamDrivers;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class StructuredOutputController {
    private final ChatClient chatClient;

    public StructuredOutputController(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder
                .build();
    }

    @GetMapping("/structured-output")
    public ResponseEntity<TeamDrivers> getStructuredOutput(@RequestParam("message") String message) {
        TeamDrivers teamDrivers = chatClient
                .prompt()
                .user(message)
                .call().entity(TeamDrivers.class);

        return ResponseEntity.ok(teamDrivers);
    }

}
