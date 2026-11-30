package org.example.notification.strategy;

import org.example.notification.ChannelType;
import org.example.notification.DeliveryResult;

import java.util.Random;
import java.util.logging.Level;
import java.util.logging.Logger;

public abstract class AbstractNotification implements NotificationSender{

    private final Random random = new Random();
    private static final Logger log = Logger.getLogger(AbstractNotification.class.getName());

    private final ChannelType typeNotification;
    private final String messages;

    public AbstractNotification(ChannelType typeNotification, String messages) {
        this.typeNotification = typeNotification;
        this.messages = messages;
    }

    @Override
    public DeliveryResult send(String channel, Integer recipient) {
        log.log(Level.INFO, "Отправка уведомления для пользователя %s, тип отправки %s".formatted(recipient, channel));
        int number = getNumber();
        if (number % 2 == 0) {
            log.log(Level.INFO, "Успешная отправка %s".formatted(recipient));
            return DeliveryResult.SUCCUSS;
        }
        else {
            log.log(Level.WARNING, "Ошибка отправки %s".formatted(recipient));
            return DeliveryResult.ERROR;
        }
    }
    protected int getNumber() {
        return random.nextInt(1, 10);
    }

    public ChannelType getTypeNotification() {
        return typeNotification;
    }

    public String getMessages() {
        return messages;
    }
}
