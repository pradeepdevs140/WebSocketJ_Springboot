package pradeepdevs.project.webchatapplication.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import pradeepdevs.project.webchatapplication.modal.ChatMessage;

public interface ChatMessageRepository extends JpaRepository<ChatMessage , Long>{
	@Query()
	List<ChatMessage> findPrivateMessageBetweenTwoUsers(@Param("usre1") String user1 , @Param("user2") String user2);
}
