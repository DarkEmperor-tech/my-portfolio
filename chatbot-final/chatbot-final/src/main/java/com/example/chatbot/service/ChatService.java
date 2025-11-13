package com.example.chatbot.service;

import com.example.chatbot.model.dto.MessageDto;

import java.util.List;

public interface ChatService {

    MessageDto sendMessage(String text);

    List<MessageDto> getAllMessages();
}
