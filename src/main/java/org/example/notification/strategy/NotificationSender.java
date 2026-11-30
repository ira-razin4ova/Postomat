package org.example.notification.strategy;

import org.example.notification.DeliveryResult;

public interface NotificationSender {
    DeliveryResult send (String channel, Integer recipient);
}
