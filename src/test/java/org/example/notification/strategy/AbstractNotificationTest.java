package org.example.notification.strategy;

import org.example.notification.DeliveryResult;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AbstractNotificationTest {

    @Test
    void when_send_then_success() {

        EmailSender sender = new EmailSender(){
            @Override
            protected int getNumber() {
                return 2;
            }
        };
        DeliveryResult result = sender.send("EMAIL", 101);
        assertEquals(DeliveryResult.SUCCUSS, result);
    }

    @Test
    void when_send_then_error() {

        EmailSender sender = new EmailSender(){
            @Override
            protected int getNumber() {
                return 3;
            }
        };
        DeliveryResult result = sender.send("EMAIL", 101);
        assertEquals(DeliveryResult.ERROR, result);
    }
}