package com.ethan.distributed_chat_backend.redis;

import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

@Service
public class RedisSubscriber {

    private final SimpMessagingTemplate messagingTemplate;

    public RedisSubscriber(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }

    public void receiveMessage(RedisMessage message) {

        System.out.println("========== REDIS RECEIVED ==========");
        System.out.println(message.getRoomId());
        System.out.println(message.getSender());
        System.out.println(message.getContent());

        messagingTemplate.convertAndSend(
                "/topic/rooms/" + message.getRoomId(),
                message
        );
    }
}
