package com.ethan.distributed_chat_backend.controller;

import com.ethan.distributed_chat_backend.dto.CreateMessageRequest;
import com.ethan.distributed_chat_backend.service.MessageService;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.stereotype.Controller;

import java.security.Principal;

@Controller
public class ChatWebSocketController {

    private final MessageService messageService;

    public ChatWebSocketController(MessageService messageService) {
        this.messageService = messageService;
    }

    @MessageMapping("/send")
    public void sendMessage(CreateMessageRequest request,
                            Principal principal) {

        System.out.println("Controller received: " + request.getContent());
        System.out.println("Authenticated user: " + principal.getName());

        messageService.createMessage(request.getRoomId(), request, principal.getName());

    }
}
