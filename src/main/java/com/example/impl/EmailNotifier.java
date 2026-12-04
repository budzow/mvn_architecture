package com.example.impl;

import com.example.internal.Notifier;

public class EmailNotifier implements Notifier {

    @Override
    public String notify(String recipient, String message) {
        return "Email to " + recipient + ": " + message;
    }
}
