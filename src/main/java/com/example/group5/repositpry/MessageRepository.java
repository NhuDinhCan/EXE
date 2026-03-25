package com.example.group5.repositpry;

import com.example.group5.entity.Message;
import org.springframework.data.domain.Slice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.domain.Pageable;

import java.util.List;

@Repository
public interface MessageRepository extends JpaRepository<Message, Long> {
    List<Message> findByConversationIdOrderByCreatedAtAsc(Long conversationId);

    Slice<Message> findByConversationIdOrderByCreatedAtDesc(Long conversationId, Pageable pageable);
}
