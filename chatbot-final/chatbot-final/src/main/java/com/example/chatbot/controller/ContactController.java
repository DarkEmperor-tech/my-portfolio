package com.example.chatbot.controller;

import com.example.chatbot.model.dto.ContactDto;
import com.example.chatbot.service.ContactService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/contacts")
public class ContactController {

    private final ContactService contactService;

    public ContactController(ContactService contactService) {
        this.contactService = contactService;
    }

    @GetMapping
    public ResponseEntity<List<ContactDto>> getMyContacts() {
        return ResponseEntity.ok(contactService.getMyContacts());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ContactDto> getMyContact(@PathVariable Long id) {
        return ResponseEntity.ok(contactService.getMyContact(id));
    }

    @PostMapping
    public ResponseEntity<ContactDto> createMyContact(@RequestBody ContactDto dto) {
        ContactDto created = contactService.createMyContact(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ContactDto> updateMyContact(@PathVariable Long id, @RequestBody ContactDto dto) {
        return ResponseEntity.ok(contactService.updateMyContact(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteContact(@PathVariable Long id) {
        contactService.deleteContact(id);
        return ResponseEntity.noContent().build();
    }
}
