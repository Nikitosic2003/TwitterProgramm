package com.springboot.twitter.repository;

import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name="messages")
public class Message {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    String text;

    Date date;

    @Column(name="user_id")
    Long userId;

    @Column(name="chat_id")
    Long chatId;

    public Long getId() {
        return id;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getChatId() {
        return chatId;
    }

    public void setChatId(Long chatId) {
        this.chatId = chatId;
    }

    public Message(String text, Date date, Long userId, Long chatId) {
        this.text = text;
        this.date = date;
        this.userId = userId;
        this.chatId = chatId;
    }

    public Message() {}

    @Override
    public String toString() {
        return "Message{" +
                "id=" + id +
                ", text='" + text + '\'' +
                ", date=" + date +
                ", userId=" + userId +
                ", chatId=" + chatId +
                '}';
    }
}
