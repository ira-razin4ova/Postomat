package org.example.notification.strategy;

import org.example.notification.ChannelType;

public class SmsSender  extends AbstractNotification {

    public SmsSender() {
        super(ChannelType.SMS, ConstantNotificationService.SMS_MESSAGE);
    }
}
