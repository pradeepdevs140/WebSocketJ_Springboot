package pradeepdevs.project.webchatapplication.Controller;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.messaging.simp.SimpMessageHeaderAccessor;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

import pradeepdevs.project.webchatapplication.Repository.ChatMessageRepository;
import pradeepdevs.project.webchatapplication.Service.UserService;
import pradeepdevs.project.webchatapplication.modal.ChatMessage;

@Controller
public class ChatController {
	@Autowired
	private SimpMessagingTemplate simpMessagingTemplate;
	@Autowired
	private ChatMessageRepository chatMessageRespository;

	@Autowired
	private UserService userService;
	@MessageMapping("/chat.addUser")
	@SendTo("/topic/public")
	public ChatMessage addUser(@Payload ChatMessage chatMessage , SimpMessageHeaderAccessor headerAccessor) {
		if(userService.userExits(chatMessage.getSender())) {
			// username store in the session
			headerAccessor.getSessionAttributes().put("username", chatMessage.getSender());
			userService.setUserOnlineStatus(chatMessage.getSender() , true);
			System.out.println("user added successfully " + chatMessage.getSender() + "with session id "+ headerAccessor.getSessionId());
			chatMessage.setTimeStrap(LocalDateTime.now());
			if(chatMessage.getContent()==null) {
				chatMessage.setContent("");
			}
			return chatMessageRespository.save(chatMessage);
		
		}
		return null;
		
		
	}
	@MessageMapping("/chat.sendMessage")
	@SendTo("/topic/public")
	public ChatMessage sendmessage(@Payload ChatMessage chatMessage) {
		
		if(userService.userExits(chatMessage.getSender())) {
			if(chatMessage.getTimeStrap()==null) {
				chatMessage.setTimeStrap(LocalDateTime.now());
			}
			if(chatMessage.getContent()==null) {
				chatMessage.setContent("");
			}
			return chatMessageRespository.save(chatMessage);
		}
		return null;
	}
	@MessageMapping("/chat.sendprivateMessage")
	
	public void privateMessage(@Payload ChatMessage chatMessage , SimpMessageHeaderAccessor headerAccessor) {
		
		if(userService.userExits(chatMessage.getSender()) && userService.userExits(chatMessage.getRecepient())) {
			if(chatMessage.getTimeStrap()==null) {
				chatMessage.setTimeStrap(LocalDateTime.now());
			}
			if(chatMessage.getContent()==null) {
				chatMessage.setContent("");
				
			}

			chatMessage.setType(ChatMessage.MessageType.PRIVATE_MESSAGE);
			ChatMessage saveMessage =  chatMessageRespository.save(chatMessage);
			System.out.println("Message saves Successfully" + saveMessage.getId() );
			try {
				String recepientDestination = "/user/"+chatMessage.getRecepient()+"/queue/private";
				System.out.println("Sending message to destination " +recepientDestination );
				simpMessagingTemplate.convertAndSend(recepientDestination, saveMessage);
				String senderDestination = "/user/"+chatMessage.getSender()+"/queue/private";
				System.out.println("Sending message to destination " +senderDestination );
				simpMessagingTemplate.convertAndSend(senderDestination, saveMessage);
			}
			catch(Exception e) {
				System.out.println("Error occured while sending the message" + e.getMessage());
				e.printStackTrace();
			}
			
		}
		else {
			System.out.println("Error : Sender "+chatMessage.getSender() + "or recipent "+ chatMessage.getRecepient() + " does Not Exist");
		}
	

	}
	
}

