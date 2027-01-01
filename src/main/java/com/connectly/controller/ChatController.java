package com.connectly.controller;

import com.connectly.model.ChatMessage;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

@Controller
public class ChatController {

    @MessageMapping("/chat.send")
    @SendTo("/topic/public")
    public ChatMessage sendMessage(@Payload ChatMessage message) {
        message.setTime(LocalTime.now().format(DateTimeFormatter.ofPattern("hh:mm a")));
        if (message.getType() == null || message.getType().isBlank()) {
            message.setType("CHAT");
        }
        return message;
    }

    @MessageMapping("/chat.join")
    @SendTo("/topic/public")
    public ChatMessage join(@Payload ChatMessage message) {
        message.setType("JOIN");
        message.setContent(message.getSender() + " joined the conversation");
        message.setTime(LocalTime.now().format(DateTimeFormatter.ofPattern("hh:mm a")));
        return message;
    }
}
