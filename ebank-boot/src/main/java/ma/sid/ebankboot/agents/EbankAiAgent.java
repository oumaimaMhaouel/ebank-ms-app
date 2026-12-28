package ma.sid.ebankboot.agents;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.session.SessionService;
import org.springframework.ai.session.advisor.SessionAdvisors;
import org.springframework.ai.session.advisor.SessionMemoryAdvisor;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class EbankAiAgent {

    private ChatClient chatClient;

    public EbankAiAgent(ChatClient.Builder chatClient, SessionService sessionService,
                        ToolCallbackProvider toolCallbackProvider) {
        this.chatClient = chatClient
                .defaultAdvisors(SessionAdvisors.builder(sessionService)

                        .build()
                )
                .defaultTools(toolCallbackProvider)
                .build();
    }


    public String chat(String message, String sessionId) {

        if (sessionId == null || sessionId.isBlank()) {
            sessionId = UUID.randomUUID().toString();
        }

        String finalSessionId = sessionId;
        return chatClient.prompt()
                .user(message)
                .advisors(a -> a.param(
                        SessionMemoryAdvisor.SESSION_ID_CONTEXT_KEY,
                        finalSessionId
                ))
                .call()
                .content();
    }
}
