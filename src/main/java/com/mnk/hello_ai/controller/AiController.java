package com.mnk.hello_ai.controller;

import com.mnk.hello_ai.service.AiService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AiController {

    private final AiService aiService;

    public AiController(AiService aiService) {
        this.aiService = aiService;
    }

    @GetMapping("/hello")
    public String getHello() {
        return "HELLO";
    }

    @GetMapping("/api/ai/ask")
    public String ask(@RequestParam String prompt) {
        return aiService.getCompletion(prompt);
    }
}
