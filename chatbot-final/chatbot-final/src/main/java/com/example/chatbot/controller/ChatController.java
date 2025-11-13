package com.example.chatbot.controller;

import com.example.chatbot.model.dto.MessageDto;
import com.example.chatbot.service.ChatService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/chat")
public class ChatController {

    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @PostMapping
    public ResponseEntity<MessageDto> send(@RequestBody String text) {
        return ResponseEntity.ok(chatService.sendMessage(text));
    }

    @GetMapping
    public ResponseEntity<List<MessageDto>> history() {
        return ResponseEntity.ok(chatService.getAllMessages());
    }
}
