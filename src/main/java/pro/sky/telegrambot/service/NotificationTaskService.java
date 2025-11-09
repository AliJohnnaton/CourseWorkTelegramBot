package pro.sky.telegrambot.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pro.sky.telegrambot.model.NotificationTask;
import pro.sky.telegrambot.repository.NotificationTaskRepository;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

@Service
public class NotificationTaskService {

    private final NotificationTaskRepository repository;
    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");

    public NotificationTaskService(NotificationTaskRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public String saveNotification(Long chatId, String text) {
        String[] parts = text.split(" ", 3);
        if (parts.length < 3) {
            return "Неверный формат. Используй: 01.01.2025 20:00 текст напоминания";
        }

        String datePart = parts[0] + " " + parts[1];
        String message = parts[2];

        try {
            LocalDateTime dateTime = LocalDateTime.parse(datePart, formatter);
            NotificationTask task = new NotificationTask(chatId, message, dateTime);
            repository.save(task);
            return "Напоминание сохранено на " + dateTime.format(formatter);
        } catch (DateTimeParseException e) {
            return "Ошибка: неверный формат даты и времени. Пример: 01.01.2025 20:00 Купить торт";
        }
    }
}
