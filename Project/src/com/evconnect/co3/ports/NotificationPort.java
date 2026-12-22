package com.evconnect.co3.ports;

/**
 * CO-3: Domain-level port for sending user booking/charging notifications.
 */
public interface NotificationPort {
    void notifyUser(String userEmail, String message);
}
