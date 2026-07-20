package com.ethan.distributed_chat_backend.controller;

import com.ethan.distributed_chat_backend.dto.CreateMessageRequest;
import com.ethan.distributed_chat_backend.model.Message;
import com.ethan.distributed_chat_backend.service.MessageService;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

@Controller
public class ChatWebSocketController {

    private final MessageService messageService;

    public ChatWebSocketController(MessageService messageService) {
        this.messageService = messageService;
    }

    @MessageMapping("/send")
    public void sendMessage(CreateMessageRequest request) {

        System.out.println("Controller received: " + request.getContent());

        messageService.createMessage(request.getRoomId(), request);

    }
}
