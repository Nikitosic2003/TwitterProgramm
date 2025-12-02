package com.springboot.twitter.repository;

import jakarta.persistence.*;

@Entity
@Table(name="chats")
public class Chat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @Column(name="user_id_who_you_write")
    int userIdWhoYouWrite;

    public Long getId() {
        return id;
    }

    public int getIdUserWhoYouWrite() {
        return userIdWhoYouWrite;
    }

    public void setUserWhoYouWrite(int userWhoYouWrite) {
        this.userIdWhoYouWrite = userWhoYouWrite;
    }

    @Override
    public String toString() {
        return "Chat{" +
                "id=" + id +
                " , userIdWhoYouWrite=" + userIdWhoYouWrite +
                '}';
        
    }
}
