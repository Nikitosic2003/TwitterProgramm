package com.springboot.twitter.service;

import com.springboot.twitter.repository.Chat;
import com.springboot.twitter.repository.ChatRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChatService {

    private final ChatRepository chatRepository;

    public ChatService(ChatRepository chatRepository) {
        this.chatRepository = chatRepository;
    }

    public Chat createChat(Chat chat) {
        return chatRepository.save(chat);
    }

    public Chat getChat(Long id) {
        return chatRepository.findById(id).get();
    }

    public List<Chat> getChatsByUserId(Long userId) {
        return chatRepository.findByUserId(userId).get();
    }

    public void deleteChat(Long id) {
        chatRepository.deleteById(id);
    }
}
