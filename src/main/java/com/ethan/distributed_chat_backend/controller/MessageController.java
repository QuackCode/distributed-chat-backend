package com.ethan.distributed_chat_backend.controller;

import com.ethan.distributed_chat_backend.model.Message;
import com.ethan.distributed_chat_backend.service.MessageService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/rooms")
public class MessageController {

    private final MessageService messageService;

    public MessageController(MessageService messageService) {
        this.messageService = messageService;
    }

    @GetMapping("/{roomId}/messages")
    public List<Message> getMessages(
            @PathVariable Long roomId) {

        return messageService.getMessagesForRoom(roomId);
    }
}
