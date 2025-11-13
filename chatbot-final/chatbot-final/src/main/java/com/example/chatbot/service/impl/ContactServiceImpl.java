package com.example.chatbot.service.impl;

import com.example.chatbot.exception.AccessDeniedAppException;
import com.example.chatbot.exception.NotFoundException;
import com.example.chatbot.model.Contact;
import com.example.chatbot.model.User;
import com.example.chatbot.model.dto.ContactDto;
import com.example.chatbot.repository.ContactRepository;
import com.example.chatbot.service.ContactService;
import com.example.chatbot.service.UserService;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ContactServiceImpl implements ContactService {

    private final ContactRepository contactRepository;
    private final UserService userService;

    public ContactServiceImpl(ContactRepository contactRepository, UserService userService) {
        this.contactRepository = contactRepository;
        this.userService = userService;
    }

    @Override
    @Transactional(readOnly = true)
    @Cacheable("contacts")
    public List<ContactDto> getMyContacts() {
        User current = userService.getCurrentUser();
        return contactRepository.findByOwner(current).stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    @Cacheable(value = "contact", key = "#id")
    public ContactDto getMyContact(Long id) {
        User current = userService.getCurrentUser();
        Contact contact = contactRepository.findByIdAndOwner(id, current)
                .orElseThrow(() -> new NotFoundException("Contact not found"));
        return toDto(contact);
    }

    @Override
    @Transactional
    @CacheEvict(value = {"contacts", "contact"}, allEntries = true)
    public ContactDto createMyContact(ContactDto dto) {
        User current = userService.getCurrentUser();
        Contact contact = Contact.builder()
                .fullName(dto.getFullName())
                .phone(dto.getPhone())
                .birthDate(dto.getBirthDate())
                .owner(current)
                .build();
        return toDto(contactRepository.save(contact));
    }

    @Override
    @Transactional
    @CacheEvict(value = {"contacts", "contact"}, allEntries = true)
    public ContactDto updateMyContact(Long id, ContactDto dto) {
        User current = userService.getCurrentUser();
        Contact contact = contactRepository.findByIdAndOwner(id, current)
                .orElseThrow(() -> new NotFoundException("Contact not found"));
        contact.setFullName(dto.getFullName());
        contact.setPhone(dto.getPhone());
        contact.setBirthDate(dto.getBirthDate());
        return toDto(contactRepository.save(contact));
    }

    @Override
    @Transactional
    @PreAuthorize("hasRole('ADMIN')")
    @CacheEvict(value = {"contacts", "contact"}, allEntries = true)
    public void deleteContact(Long id) {
        Contact contact = contactRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Contact not found"));
        contactRepository.delete(contact);
    }

    private ContactDto toDto(Contact contact) {
        ContactDto dto = new ContactDto();
        dto.setId(contact.getId());
        dto.setFullName(contact.getFullName());
        dto.setPhone(contact.getPhone());
        dto.setBirthDate(contact.getBirthDate());
        return dto;
    }
}
