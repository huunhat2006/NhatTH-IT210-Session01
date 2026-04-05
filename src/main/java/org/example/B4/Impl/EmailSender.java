package org.example.B4.Impl;

public interface EmailSender {
    void sendEmail(String to, String subject, String body);

    void send(String message);
}
