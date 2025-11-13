package com.example.chatbot.model.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class ContactDto {

    private Long id;
    private String fullName;
    private String phone;
    private LocalDate birthDate;
}
