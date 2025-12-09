package com.botconsulta.BotConsulta.bot;
import com.botconsulta.BotConsulta.service.ConsultaService;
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

    private final ConsultaService consultaService;

    public BotConfi(ConsultaService consultaService) {
        this.consultaService = consultaService;
    }

    @EventListener({ContextRefreshedEvent.class})
    public void init() throws TelegramApiException {
        TelegramBotsApi telegramBotsApi = new TelegramBotsApi(DefaultBotSession.class);

        try {
            telegramBotsApi.registerBot(new BotConsulta(botToken, botUsername, consultaService));
            System.out.println("Bot de Consulta iniciado correctamente en Telegram.");
        } catch (TelegramApiException e) {
            System.err.println("Error al registrar el Bot de Consulta: " + e.getMessage());
        }
    }
}