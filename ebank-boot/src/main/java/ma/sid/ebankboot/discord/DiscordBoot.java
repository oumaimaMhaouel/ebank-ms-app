package ma.sid.ebankboot.discord;

import com.zgamelogic.discord.annotations.DiscordController;
import com.zgamelogic.discord.annotations.DiscordMapping;
import ma.sid.ebankboot.agents.EbankAiAgent;
import net.dv8tion.jda.api.events.message.MessageReceivedEvent;
import org.springframework.ai.chat.prompt.Prompt;

@DiscordController
public class DiscordBoot {

    private EbankAiAgent ebankAiAgent;
    public DiscordBoot(EbankAiAgent ebankAiAgent) {
        this.ebankAiAgent = ebankAiAgent;
    }

    public void onMessage(String answer, String sessionId) {
        ebankAiAgent.chat( new Prompt(answer), sessionId);
    }


    @DiscordMapping
    public void perform(MessageReceivedEvent event,String sessionId) {
        if (event.getAuthor().isBot()) return;
        String query=event.getMessage().getContentRaw();
        String response=ebankAiAgent.chat(new Prompt(query), sessionId);
        event.getChannel().sendMessage(response).queue();
    }

}
