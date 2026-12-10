package org.josamtechie.controller;

import org.josamtechie.service.AIChatService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/ai-chat")
public class AIChatController
{

    private final AIChatService service;

    public AIChatController(AIChatService service)
    {
        this.service = service;
    }

    @GetMapping("/chat/{username}")
    public String chatWithAI(@PathVariable String username, @RequestParam String message)
    {
        return service.chatWithAI(username, message);
    }
}
