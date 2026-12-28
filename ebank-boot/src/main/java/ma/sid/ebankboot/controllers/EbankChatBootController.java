package ma.sid.ebankboot.controllers;

import ma.sid.ebankboot.agents.EbankAiAgent;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class EbankChatBootController {

    private  EbankAiAgent ebankAiAgent;

    public EbankChatBootController(EbankAiAgent ebankAiAgent) {
        this.ebankAiAgent = ebankAiAgent;
    }

    @GetMapping("/chat")
    public String chat(
            @RequestParam String message,
            @RequestParam(required = false) String sessionId) {
        return ebankAiAgent.chat(message, sessionId);
    }


}
