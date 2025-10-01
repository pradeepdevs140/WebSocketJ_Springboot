package pradeepdevs.project.webchatapplication.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import pradeepdevs.project.webchatapplication.modal.ChatMessage;

public interface ChatMessageRepository extends JpaRepository<ChatMessage , Long> {

    @Query("SELECT m FROM ChatMessage m " +
           "WHERE (m.sender = :user1 AND m.recepient = :user2) " +
           "   OR (m.sender = :user2 AND m.recepient = :user1) " +
           "ORDER BY m.timeStrap ASC")
    List<ChatMessage> findPrivateMessageBetweenTwoUsers(
            @Param("user1") String user1,
            @Param("user2") String user2);
}
