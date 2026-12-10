package org.josamtechie.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.session.SessionService;
import org.springframework.ai.session.advisor.SessionAdvisors;
import org.springframework.ai.session.compaction.TurnCountTrigger;
import org.springframework.ai.session.compaction.WindowCompactionStrategy;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AIChatClientConfiguration
{

    /**
     * ChatClient wired with the Spring AI session advisors. The SessionService is
     * auto-configured on the MySQL DataSource by spring-ai-starter-model-session-jdbc,
     * so every conversation (session) is persisted in MySQL.
     * <p>
     * Compaction: once a session reaches 20 turns, the prompt view is reduced to the
     * last 10 turns. Older events stay stored in the database.
     */
    @Bean
    public ChatClient chatClient(ChatModel chatModel, SessionService sessionService)
    {
        return ChatClient.builder(chatModel)
                .defaultAdvisors(SessionAdvisors.builder(sessionService)
                        .compaction(new TurnCountTrigger(20),
                                WindowCompactionStrategy.builder().lastTurns(10).build())
                        .build())
                .build();
    }
}
