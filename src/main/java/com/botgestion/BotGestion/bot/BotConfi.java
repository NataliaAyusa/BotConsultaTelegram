package com.botgestion.BotGestion.bot;
import com.botgestion.BotGestion.service.GestionService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.context.event.EventListener;
import org.telegram.telegrambots.meta.TelegramBotsApi;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.updatesreceivers.DefaultBotSession;

@Configuration
public class BotConfi {

    @Value("${telegram.bot.token}")
    private String botToken;

    @Value("${telegram.bot.username}")
    private String botUsername;

    private final GestionService gestionService;

    public BotConfi(GestionService gestionService) {
        this.gestionService = gestionService;
    }


    @EventListener({ContextRefreshedEvent.class})
    public void init() throws TelegramApiException {
        TelegramBotsApi telegramBotsApi = new TelegramBotsApi(DefaultBotSession.class);

        try {
            telegramBotsApi.registerBot(new BotGestion(botToken, botUsername, gestionService));
            System.out.println("Bot de Gestión iniciado correctamente en Telegram.");
        } catch (TelegramApiException e) {
            System.err.println("Error al registrar el Bot de Gestión: " + e.getMessage());
        }
    }
}