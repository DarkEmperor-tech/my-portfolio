package com.example.chatbot.service;

import com.example.chatbot.model.Contact;
import com.example.chatbot.model.dto.ContactDto;

import java.util.List;

public interface ContactService {

    List<ContactDto> getMyContacts();

    ContactDto getMyContact(Long id);

    ContactDto createMyContact(ContactDto dto);

    ContactDto updateMyContact(Long id, ContactDto dto);

    void deleteContact(Long id);
}
