package pro.sky.telegrambot.listener;

import com.pengrad.telegrambot.TelegramBot;
import com.pengrad.telegrambot.UpdatesListener;
import com.pengrad.telegrambot.model.Update;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import java.util.List;

@Service
public class TelegramBotUpdatesListener implements UpdatesListener {

    private Logger logger = LoggerFactory.getLogger(TelegramBotUpdatesListener.class);

    @Autowired
    private TelegramBot telegramBot;

    @PostConstruct
    public void init() {
        telegramBot.setUpdatesListener(this);
    }

    @Override
    public int process(List<Update> updates) {
        updates.forEach(update -> {
            logger.info("Processing update: {}", update);

            // Проверяем, что апдейт содержит сообщение (а не, например, фото или callback)
            if (update.message() != null && update.message().text() != null) {
                String messageText = update.message().text();
                long chatId = update.message().chat().id();

                // Проверяем, что это команда /start
                if (messageText.equals("/start")) {
                    String welcomeText = "Привет! 👋 Я бот-напоминалка.\n" +
                            "Отправь мне сообщение в формате:\n" +
                            "01.01.2025 20:00 Сделать домашнюю работу\n" +
                            "и я напомню тебе об этом в нужное время!";

                    telegramBot.execute(new com.pengrad.telegrambot.request.SendMessage(chatId, welcomeText));
                    logger.info("Sent welcome message to chat {}", chatId);
                }
            }
        });
        return UpdatesListener.CONFIRMED_UPDATES_ALL;
    }


}
