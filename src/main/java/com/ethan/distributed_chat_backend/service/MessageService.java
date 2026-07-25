package com.ethan.distributed_chat_backend.service;

import com.ethan.distributed_chat_backend.dto.CreateMessageRequest;
import com.ethan.distributed_chat_backend.model.Message;
import com.ethan.distributed_chat_backend.model.Room;
import com.ethan.distributed_chat_backend.redis.RedisMessage;
import com.ethan.distributed_chat_backend.redis.RedisPublisher;
import com.ethan.distributed_chat_backend.repository.MessageRepository;
import com.ethan.distributed_chat_backend.repository.RoomRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class MessageService {

    private final MessageRepository messageRepository;
    private final RoomRepository roomRepository;
    private final RedisPublisher redisPublisher;

    public MessageService(MessageRepository messageRepository,
                          RoomRepository roomRepository,
                          RedisPublisher redisPublisher) {

        this.messageRepository = messageRepository;
        this.roomRepository = roomRepository;
        this.redisPublisher = redisPublisher;
    }

    public Message createMessage(Long roomId, CreateMessageRequest request, String senderUsername) {

        if (request.getContent() == null || request.getContent().isBlank()) {
            return null;
        }

        Room room = roomRepository.findById(roomId).orElse(null);

        if (room == null) {
            return null;
        }

        Message message = new Message();

        message.setRoomId(roomId);
        message.setSenderUsername(senderUsername);
        message.setContent(request.getContent());
        message.setTimestamp(LocalDateTime.now());

        Message savedMessage = messageRepository.save(message);

        RedisMessage redisMessage = new RedisMessage(
                savedMessage.getRoomId(),
                savedMessage.getSenderUsername(),
                savedMessage.getContent()
        );

        redisPublisher.publish(redisMessage);

        return savedMessage;
    }

    public List<Message> getMessagesForRoom(Long roomId) {

        Room room = roomRepository.findById(roomId).orElse(null);

        if (room == null) {
            return null;
        }

        return messageRepository.findByRoomId(roomId);
    }
}
