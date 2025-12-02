package com.springboot.twitter.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Optional;

public interface MessageRepository extends JpaRepository<Message, Long> {

    @Query(value = "select * from messages where chat_id = :chatId", nativeQuery = true)
    Optional<List<Message>> findByChatId(@Param("chatId") Long chatId);
}
