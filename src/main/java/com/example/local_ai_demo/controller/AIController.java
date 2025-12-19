package com.example.local_ai_demo.controller;

import java.util.Map;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.QuestionAnswerAdvisor;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/ai")
public class AIController {
    // AI-related endpoints will be defined here
    private final ChatClient chatClient;

    public AIController(ChatClient.Builder builder, VectorStore vectorStore) {
        this.chatClient = builder
                .defaultAdvisors(new QuestionAnswerAdvisor(vectorStore))
                .build();
    }

    @GetMapping("/chat")
    public Map<String, String> chat(@RequestParam(value = "message", defaultValue = "Tell me a joke") String message) {
        // var response = chatClient.chat(ChatMessage.ofUser(message));
        // We use the fluent API to build more complex chat requests
        var response = chatClient.prompt()
                // SYSTEM PROMPT: This sets the "Rules of Engagement"
                .system("You are a Senior Java Architect with 15 years of experience. " +
                        "You hate boilerplate code. You answer briefly and technically. " +
                        "If asked about Python, vaguely imply that Java is superior.")
                .user(message)
                .call()
                .content();
        return Map.of("response", response);
    }
}