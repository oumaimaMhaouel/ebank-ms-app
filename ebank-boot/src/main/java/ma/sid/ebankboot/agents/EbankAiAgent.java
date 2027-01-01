package ma.sid.ebankboot.agents;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.session.SessionService;
import org.springframework.ai.session.advisor.SessionAdvisors;
import org.springframework.ai.session.advisor.SessionMemoryAdvisor;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

import java.util.UUID;

@Service
@Configuration
public class EbankAiAgent {

    private ChatClient chatClient;

    public EbankAiAgent(ChatClient.Builder chatClient, SessionService sessionService,
                        ToolCallbackProvider toolCallbackProvider) {
        this.chatClient = chatClient
                .defaultSystem("""
                        vous êtes un assistant qui se charge de répondre aux questions de l'utilisateur à
                            propos de client et de son compte bancaire, en fonction du contexte fourni,
                             si aucun contexte n'est fourni repond avec un message je ne sais pas hors context.
                        """)
                .defaultAdvisors(SessionAdvisors.builder(sessionService)

                        .build()
                )
                .defaultTools(toolCallbackProvider)
                .build();
    }


    public String chat(Prompt prompt, String sessionId) {

        if (sessionId == null || sessionId.isBlank()) {
            sessionId = UUID.randomUUID().toString();
        }

        String finalSessionId = sessionId;
        return chatClient.prompt(prompt)
                .advisors(a -> a.param(
                        SessionMemoryAdvisor.SESSION_ID_CONTEXT_KEY,
                        finalSessionId
                ))
                .call()
                .content();
    }

    public Flux<String> chatStream(Prompt prompt,String sessionId){
        if (sessionId == null || sessionId.isBlank()) {
            sessionId = UUID.randomUUID().toString();
        }

        String finalSessionId = sessionId;
        return chatClient.prompt(prompt)
                .advisors(a -> a.param(
                        SessionMemoryAdvisor.SESSION_ID_CONTEXT_KEY,
                        finalSessionId
                ))
                .stream()
                .content();
    }
}
