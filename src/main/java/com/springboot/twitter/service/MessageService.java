package com.springboot.twitter.service;

import com.springboot.twitter.repository.Message;
import com.springboot.twitter.repository.MessageRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MessageService {

    private final MessageRepository messageRepository;

    public MessageService(MessageRepository messageRepository) {
        this.messageRepository = messageRepository;
    }

    public Message createMessage(Message message) {
        return messageRepository.save(message);
    }

    public List<Message> getMessagesByChatId(Long chatId) {
        if (chatId == null) {
            throw new IllegalArgumentException("chatId is not found");
        }
        return messageRepository.findByChatId(chatId).get();
    }

    public Message getMessage(Long id) {
        return messageRepository.findById(id).get();
    }

    public void deleteMessage(Long id) {
        messageRepository.deleteById(id);
    }
}
