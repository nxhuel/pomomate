package com.nxhu.pomomate.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.nxhu.pomomate.persistence.entity.ChatMessageEntity;
import com.nxhu.pomomate.persistence.repository.ChatMessageRepository;
import com.nxhu.pomomate.service.ChatMessageService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ChatMessageServiceImpl implements ChatMessageService {

	private final ChatMessageRepository chatMessageRepository;

	@Override
	public ChatMessageEntity save(ChatMessageEntity chatMessageEntity) {
		return chatMessageRepository.save(chatMessageEntity);
	}

	@Override
	public List<ChatMessageEntity> findRoomById(Long roomId) {
		return chatMessageRepository.findByRoomId(roomId);
	}

}
