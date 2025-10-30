package com.nxhu.pomomate.controller;

import java.security.Principal;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.nxhu.pomomate.configuration.WebSocketEventListener;
import com.nxhu.pomomate.dto.ChatMessage;
import com.nxhu.pomomate.persistence.entity.ChatMessageEntity;
import com.nxhu.pomomate.service.ChatMessageService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
@CrossOrigin("*")
public class WebSocketController {

	private final ChatMessageService chatMessageService;
	private final WebSocketEventListener webSocketEventListener;

	@MessageMapping("/chat/{roomId}")
	@SendTo("/topic/{roomId}")
	public ChatMessage chat(@DestinationVariable Long roomId, ChatMessage message, Principal principal,
			StompHeaderAccessor accessor) {
		String sessionId = accessor.getSessionId();
		webSocketEventListener.addUserToRoom(roomId, sessionId);

		System.out.println(message);

		ChatMessageEntity chatMessageEntity = new ChatMessageEntity();
		chatMessageEntity.setUsername(message.getUser());
		chatMessageEntity.setMessage(message.getMessage());
		chatMessageEntity.setRoomId(roomId);

		chatMessageService.save(chatMessageEntity);

		return new ChatMessage(message.getMessage(), message.getUser());
	}

	@GetMapping("/api/chat/{roomId}")
	public ResponseEntity<List<ChatMessageEntity>> getAllChatMessages(@PathVariable Long roomId) {
		List<ChatMessageEntity> response = chatMessageService.findRoomById(roomId);

		return new ResponseEntity<List<ChatMessageEntity>>(response, HttpStatus.OK);
	}

}
