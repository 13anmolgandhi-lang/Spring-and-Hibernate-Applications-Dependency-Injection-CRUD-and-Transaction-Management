package com.example.di;

import org.springframework.beans.factory.annotation.Autowired;

public class MessageController {
    private MessageService service;

    @Autowired
    public MessageController(MessageService service) {
        this.service = service;
    }

    public void processMessage(String msg) {
        service.sendMessage(msg);
    }
}
