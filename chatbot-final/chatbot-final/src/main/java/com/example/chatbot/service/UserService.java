package com.example.chatbot.service;

import com.example.chatbot.model.User;
import com.example.chatbot.model.dto.UserRegistrationDto;

public interface UserService {

    User register(UserRegistrationDto dto);

    User getCurrentUser();
}
