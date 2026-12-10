package org.josamtechie.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.session.advisor.SessionAdvisors;
import org.springframework.stereotype.Service;

@Service
public class AIChatService
{

    private final ChatClient chatClient;

    public AIChatService(ChatClient chatClient)
    {
        this.chatClient = chatClient;
    }

    public String chatWithAI(String username, String message)
    {
        return chatClient
                .prompt()
                .user(message)
                .advisors(SessionAdvisors.session(username))
                .call()
                .content();
    }
}
