package pradeepdevs.project.webchatapplication.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import pradeepdevs.project.webchatapplication.modal.ChatMessage;

public interface ChatMessageRepository extends JpaRepository<ChatMessage , Long>{

}
