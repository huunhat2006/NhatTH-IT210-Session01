package org.example.B4.Impl;

public interface SmsSender {
    void sendSms(String to, String message);

    void send(String message);
}
