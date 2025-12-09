package com.botgestion.BotGestion.bot;
import com.botgestion.BotGestion.model.Profesional;
import com.botgestion.BotGestion.model.Oficio;
import com.botgestion.BotGestion.model.Ciudad;
import com.botgestion.BotGestion.service.GestionService;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

public class BotGestion extends TelegramLongPollingBot {

    private final GestionService gestionService;
    private final String botUsername;

    public BotGestion(String botToken, String botUsername, GestionService gestionService) {
        super(botToken);
        this.gestionService = gestionService;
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

        if (messageText.startsWith("/agregar")) {
            String[] partes = messageText.substring("/agregar".length()).trim().split("\\|");

            if (partes.length == 3) {
                try {
                    String nombre = partes[0].trim();
                    String oficio = partes[1].trim();
                    String ciudad = partes[2].trim();

                    Oficio nuevoOficio = new Oficio();
                    Ciudad nuevaCiudad = new Ciudad(null, ciudad);

                    Profesional nuevoProfesional = new Profesional(null, nombre, nuevoOficio, nuevaCiudad);

                    gestionService.guardarProfesional(nuevoProfesional);


                    sendMessage(chatId, "**Registro Exitoso**\nProfesional: " + nombre + " agregado al directorio.");
                } catch (Exception e) {

                    e.printStackTrace();
                    sendMessage(chatId, " Error al guardar. Verifica el formato. Use: `/agregar Nombre | Oficio | Ciudad`");
                }
            } else {
                sendMessage(chatId, "Formato incorrecto. Use: `/agregar Nombre | Oficio | Ciudad`");
            }
        }
        else if (messageText.startsWith("/eliminar")) {
            try {
                Long id = Long.parseLong(messageText.substring("/eliminar".length()).trim());
                gestionService.eliminarProfesional(id);
                sendMessage(chatId, "🗑️ **Baja Exitosa**\nEl registro con ID " + id + " ha sido eliminado.");
            } catch (NumberFormatException e) {
                sendMessage(chatId, "Error: Debe ingresar un ID numérico. Use: `/eliminar 12`");
            } catch (Exception e) {
                sendMessage(chatId, "Error: No se pudo eliminar el registro o el ID no existe.");
            }
        }
        else {
            sendMessage(chatId, "Comando no reconocido. Comandos disponibles: /agregar, /eliminar.");
        }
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