package ma.sid.ebankboot.telegram;

import jakarta.annotation.PostConstruct;
import ma.sid.ebankboot.agents.EbankAiAgent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.content.Media;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Component;
import org.springframework.util.MimeTypeUtils;
import org.telegram.telegrambots.meta.TelegramBotsApi;
import org.telegram.telegrambots.meta.api.methods.ActionType;
import org.telegram.telegrambots.meta.api.methods.GetFile;
import org.telegram.telegrambots.meta.api.methods.send.SendChatAction;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.File;
import org.telegram.telegrambots.meta.api.objects.PhotoSize;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.updatesreceivers.DefaultBotSession;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

@Component
public class TelegramBot  extends org.telegram.telegrambots.bots.TelegramLongPollingBot{

    private static final Logger log = LoggerFactory.getLogger(TelegramBot.class);

    @Value("${telegram.token}")
    private String telegramBotToken;

    private EbankAiAgent ebankAiAgent;

    public TelegramBot(EbankAiAgent ebankAiAgent) {
        this.ebankAiAgent = ebankAiAgent;
    }

    @PostConstruct
    public void registerTelegramBot() {
        try {
            TelegramBotsApi telegramBotsApi = new TelegramBotsApi(DefaultBotSession.class);
            telegramBotsApi.registerBot(this);

        } catch (TelegramApiException exception) {
            log.error("Telegram bot registration failed", exception);
        }


    }


    @Override
    public void onUpdateReceived(Update request) {
        try {
            if (!request.hasMessage()) return;
            String messageText = request.getMessage().getText();
            Long chatId=request.getMessage().getChatId();
            List<PhotoSize> photos=request.getMessage().getPhoto();
            List<Media> medias=new ArrayList<>();
            String caption=null;
            if (photos!=null) {
                caption=request.getMessage().getCaption();
                if (caption==null) {
                 caption="what do see in this image?";
                }
                for (PhotoSize ps:photos){
                    String fileId=ps.getFileId();
                    GetFile getFile=new GetFile();
                    getFile.setFileId(fileId);
                    File file=execute(getFile);
                    String filePath="https://api.telegram.org/file/bot"+telegramBotToken+"/"+file.getFilePath();
                    URL fileUrl=new URL(filePath);
                    medias.add(Media.builder()
                            .id(fileId)
                            .mimeType(MimeTypeUtils.IMAGE_PNG)
                            .data(new UrlResource(fileUrl))
                            .build()
                    );
                }
            }
            String query=messageText!=null?messageText:caption;
            UserMessage userMessage=UserMessage.builder()
                    .text(query)
                    .media(medias)
                    .build();
            sendActionType(request.getMessage().getChatId());
            String answer=ebankAiAgent.chat(new Prompt(userMessage), String.valueOf(request.getMessage().getChatId()));
            sendTelegramMessage(chatId, answer);

        } catch (TelegramApiException e) {
            throw new RuntimeException(e);
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
    }
    private void sendActionType( long chatId) throws TelegramApiException {
        SendChatAction sendChatAction=new SendChatAction();
        sendChatAction.setChatId(chatId);
        sendChatAction.setAction(ActionType.TYPING);
        execute(sendChatAction);
    }
    private void sendTelegramMessage(Long chatId,String text) throws TelegramApiException {
        SendMessage sendMessage= new SendMessage(String.valueOf(chatId),text);
        execute(sendMessage);
    }
    @Override
    public String getBotUsername() {
        return "Workdeepbot";
    }

    @Override
    public String getBotToken() {
        return telegramBotToken;
    }
}
