package com.springboot.twitter.controller;

import com.springboot.twitter.repository.Chat;
import com.springboot.twitter.service.ChatService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "api/chats")
public class ChatController {

    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @PostMapping
    public Chat createChat(@RequestBody Chat chat) {
        return chatService.createChat(chat);
    }

    @GetMapping(path = "{userId}")
    public List<Chat> getChats(@PathVariable Long userId) {
        return chatService.getChatsByUserId(userId);
    }

    @DeleteMapping(path = "{id }")
    public void deleteChat(@PathVariable Long id) {
        chatService.deleteChat(id);
    }
}
