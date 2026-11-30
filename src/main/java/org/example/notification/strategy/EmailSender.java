package org.example.notification.strategy;

import org.example.notification.ChannelType;

public class EmailSender extends AbstractNotification{

    public EmailSender () {
        super(ChannelType.EMAIL, ConstantNotificationService.EMAIL_MESSAGE);
    }
}
