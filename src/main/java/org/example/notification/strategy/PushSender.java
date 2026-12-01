package org.example.notification.strategy;

import org.example.notification.ChannelType;

public class PushSender extends AbstractNotification{

    public PushSender() {
        super(ChannelType.PUSH, ConstantNotificationService.PUSH_MESSAGE);
    }

}
