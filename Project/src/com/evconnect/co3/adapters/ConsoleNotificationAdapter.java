package com.evconnect.co3.adapters;

import com.evconnect.co3.ports.NotificationPort;

public class ConsoleNotificationAdapter implements NotificationPort {
    @Override
    public void notifyUser(String userEmail, String message) {
        System.out.println("[NOTIFICATION -> " + userEmail + "] " + message);
    }
}
