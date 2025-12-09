package com.botconsulta.BotConsulta.bot;
import com.botconsulta.BotConsulta.model.Profesional;
import com.botconsulta.BotConsulta.service.ConsultaService;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import java.util.List;

public class BotConsulta extends TelegramLongPollingBot {

    private final ConsultaService consultaService;
    private final String botUsername;

    public BotConsulta(String botToken, String botUsername, ConsultaService consultaService) {
        super(botToken);
        this.consultaService = consultaService;
        this.botUsername = botUsername;
    }

    @Override
    public String getBotUsername() {
        return botUsername;
    }

    @Override
    public void onUpdateReceived(Update update) {
        if (!update.hasMessage() || !update.getMessage().hasText()) {
            return;
        }

        String messageText = update.getMessage().getText();
        Long chatId = update.getMessage().getChatId();


        if (messageText.startsWith("/buscar")) {
            String query = messageText.substring("/buscar".length()).trim();
            String oficio = null;
            String ciudad = null;

            if (query.toLowerCase().contains(" en ")) {
                String[] partes = query.toLowerCase().split(" en ", 2);
                oficio = partes[0].trim();
                ciudad = partes[1].trim();
            } else {
                oficio = query;
            }

            List<Profesional> resultados = consultaService.buscarCombinado(oficio, ciudad);

            String respuesta = formatResultados(resultados, oficio, ciudad);
            sendMessage(chatId, respuesta);

        } else {
            sendMessage(chatId, "Comando no reconocido. Use: `/buscar [Oficio] en [Ciudad]` o `/buscar [Oficio]`.");
        }
    }

    private String formatResultados(List<Profesional> resultados, String oficio, String ciudad) {
        if (resultados.isEmpty()) {
            String busqueda = "";
            if (oficio != null) busqueda += "Oficio: *" + oficio + "*";
            if (ciudad != null) busqueda += (busqueda.isEmpty() ? "" : " | ") + "Ciudad: *" + ciudad + "*";

            return "Lo siento, no se encontraron profesionales para: \n" + busqueda;
        }

        StringBuilder sb = new StringBuilder();
        String filtro = (oficio != null && ciudad != null) ? " en " + ciudad : (oficio != null ? "" : " en " + ciudad);

        sb.append("**Resultados encontrados** (" + resultados.size() + ") " + filtro + ":\n\n");

        for (Profesional p : resultados) {
            sb.append("**" + p.getNombreCompleto() + "**\n");
            sb.append("Oficio: " + p.getOficio().getNombreOficio() + "\n");
            sb.append("Ciudad: " + p.getCiudad().getNombreCiudad() + "\n");
            sb.append("---\n");
        }

        return sb.toString();
    }

    private void sendMessage(Long chatId, String text) {
        SendMessage message = new SendMessage();
        message.setChatId(chatId.toString());
        message.setText(text);
        message.setParseMode("Markdown");
        try {
            execute(message);
        } catch (TelegramApiException e) {
            e.printStackTrace();
        }
    }
}