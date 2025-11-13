package com.example.chatbot.model.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class MessageDto {

    private Long id;
    private String author;
    private String text;
    private LocalDateTime createdAt;
}
