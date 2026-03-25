package com.example.group5.repositpry;

import com.example.group5.entity.Conversation;
import com.example.group5.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ConversationRepository extends JpaRepository<Conversation, Long> {

    // Dùng findFirst thay vì findBy để chống lỗi "NonUniqueResultException"
    Optional<Conversation> findFirstByUserIdAndMentorId(Long userId, Long mentorId);

    // Bạn có thể giữ lại hàm này nếu muốn tìm kiếm linh hoạt hơn
    @Query(value = "SELECT TOP 1 * FROM conversation WHERE (user_id = :u1 AND mentor_id = :u2) OR (user_id = :u2 AND mentor_id = :u1)", nativeQuery = true)
    Optional<Conversation> findChatBetweenSafe(@Param("u1") Long user1, @Param("u2") Long user2);

    @Query("SELECT u FROM Conversation c JOIN User u ON u.id = c.userId WHERE c.mentorId = :mentorId")
    List<User> findUsersByMentorId(@Param("mentorId") Long mentorId);

}
