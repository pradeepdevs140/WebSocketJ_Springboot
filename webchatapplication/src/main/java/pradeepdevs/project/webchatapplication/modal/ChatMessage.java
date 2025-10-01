package pradeepdevs.project.webchatapplication.modal;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name ="chatMessages")
public class ChatMessage {
	

	public ChatMessage(Long id, String content, String sender, String recepient, String color, LocalDateTime timeStrap,
			MessageType type) {
		super();
		this.id = id;
		Content = content;
		this.sender = sender;
		this.recepient = recepient;
		this.color = color;
		this.timeStrap = timeStrap;
		this.type = type;
	}
	public ChatMessage() {
		
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getContent() {
		return Content;
	}

	public void setContent(String content) {
		Content = content;
	}

	public String getSender() {
		return sender;
	}

	public void setSender(String sender) {
		this.sender = sender;
	}

	public String getRecepient() {
		return recepient;
	}

	public void setRecepient(String recepient) {
		this.recepient = recepient;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public LocalDateTime getTimeStrap() {
		return timeStrap;
	}

	public void setTimeStrap(LocalDateTime timeStrap) {
		this.timeStrap = timeStrap;
	}

	public MessageType getType() {
		return type;
	}

	public void setType(MessageType type) {
		this.type = type;
	}

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id ;
	
	private String Content;
	
	private String sender;
	
	private String recepient;
	
	private String color;
	@Column(nullable = false)
	private LocalDateTime timeStrap;
	@Enumerated(EnumType.STRING)
	private MessageType type;
	
	public enum MessageType{
		CHAT , PRIVATE_MESSAGE , JOIN , LEAVE, TYPING
	}
}
