package com.springboot.twitter.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface ChatRepository extends JpaRepository<Chat, Long> {

    @Query(value = "select * from chats where user_id = userId", nativeQuery = true)
    Optional<List<Chat>> findByUserId(@Param("userId") Long userId);
}
