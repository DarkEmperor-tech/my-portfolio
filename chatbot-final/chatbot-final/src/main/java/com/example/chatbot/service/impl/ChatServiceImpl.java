package com.example.chatbot.service.impl;

import com.example.chatbot.model.Message;
import com.example.chatbot.model.User;
import com.example.chatbot.model.dto.MessageDto;
import com.example.chatbot.repository.MessageRepository;
import com.example.chatbot.service.ChatService;
import com.example.chatbot.service.UserService;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ChatServiceImpl implements ChatService {

    private static final String CHAT_TOPIC = "chat-messages";

    private final MessageRepository messageRepository;
    private final UserService userService;
    private final KafkaTemplate<String, String> kafkaTemplate;

    public ChatServiceImpl(MessageRepository messageRepository, UserService userService, KafkaTemplate<String, String> kafkaTemplate) {
        this.messageRepository = messageRepository;
        this.userService = userService;
        this.kafkaTemplate = kafkaTemplate;
    }

    @Override
    @Transactional
    public MessageDto sendMessage(String text) {
        User current = userService.getCurrentUser();
        Message message = Message.builder()
                .author(current)
                .text(text)
                .createdAt(LocalDateTime.now())
                .build();
        Message saved = messageRepository.save(message);
        kafkaTemplate.send(CHAT_TOPIC, current.getUsername() + ": " + text);
        return toDto(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<MessageDto> getAllMessages() {
        return messageRepository.findAll().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    private MessageDto toDto(Message message) {
        MessageDto dto = new MessageDto();
        dto.setId(message.getId());
        dto.setAuthor(message.getAuthor().getUsername());
        dto.setText(message.getText());
        dto.setCreatedAt(message.getCreatedAt());
        return dto;
    }
}
