package org.example.notification;

import org.example.notification.strategy.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class NotificationService {

    private static final Map <ChannelType, NotificationSender> SENDER_MAP = Map.of(
            ChannelType.SMS, new SmsSender(),
            ChannelType.EMAIL, new EmailSender(),
            ChannelType.PUSH, new PushSender());

    public List <DeliveryResult > sendNotification (List <ChannelType> channels, Integer recipient) {
        if (channels == null || channels.isEmpty()) {
            throw new IllegalArgumentException("Список каналов отправки не может быть пустым");
        }

        List<DeliveryResult> resultDelivery = new ArrayList<>();

        for (ChannelType channelType : channels) {
            NotificationSender sender = SENDER_MAP.get(channelType);

            if (sender == null) {
                throw new IllegalArgumentException("Неизвестный канал отправки: " + channelType);
            }

            DeliveryResult deliveryResult = sender.send(channelType.name(), recipient);
            resultDelivery.add(deliveryResult);
        }

        return resultDelivery;
    }

}
