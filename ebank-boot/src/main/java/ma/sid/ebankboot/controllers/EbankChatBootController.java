package ma.sid.ebankboot.controllers;

import ma.sid.ebankboot.agents.EbankAiAgent;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

import java.awt.*;


@RestController
public class EbankChatBootController {

    private  EbankAiAgent ebankAiAgent;

    public EbankChatBootController(EbankAiAgent ebankAiAgent) {
        this.ebankAiAgent = ebankAiAgent;
    }

    @GetMapping(value = "/chat",produces = MediaType.TEXT_PLAIN_VALUE)
    public String chat(
            @RequestParam String answer,
            @RequestParam(required = false) String sessionId) {
        return ebankAiAgent.chat(new Prompt(answer), sessionId);
    }
    @GetMapping(value = "/chatStream",produces = MediaType.TEXT_PLAIN_VALUE)
    public Flux<String> chatStream(
            @RequestParam String answer,
            @RequestParam(required = false) String sessionId) {
        return ebankAiAgent.chatStream(new Prompt(answer), sessionId);
    }


}
