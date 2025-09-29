package pradeepdevs.project.webchatapplication.Listener;

import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.messaging.simp.SimpMessageSendingOperations;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.messaging.SessionConnectedEvent;
import org.springframework.web.socket.messaging.SessionDisconnectEvent;

import ch.qos.logback.classic.Logger;
import pradeepdevs.project.webchatapplication.Service.UserService;
import pradeepdevs.project.webchatapplication.modal.ChatMessage;

@Component
public class WebSocketListener {
	private UserService userService;
	
	private SimpMessageSendingOperations messagingTemplate;

	private static final Logger logger = (Logger) LoggerFactory.getLogger(WebSocketListener.class);
	@EventListener
	public void handleWebSocketConnectListener(SessionConnectedEvent event) {
		logger.info("Connected to web socket");
	}
	
	public void handleWebSocketDisconnectListener(SessionDisconnectEvent event) {
		
		StompHeaderAccessor headAccessor = StompHeaderAccessor.wrap(event.getMessage());
		String username = headAccessor.getSessionAttributes().get("username").toString();
		
		userService.setUserOnlineStatus(username, false);
		ChatMessage chatMessage = new ChatMessage();
		chatMessage.setType(ChatMessage.MessageType.LEAVE);
		chatMessage.setSender(username);
		messagingTemplate.convertAndSend("/topic/public" , chatMessage);
		
		
	}
	
}
