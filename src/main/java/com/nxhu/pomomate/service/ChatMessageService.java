package com.nxhu.pomomate.service;

import java.util.List;

import com.nxhu.pomomate.persistence.entity.ChatMessageEntity;

public interface ChatMessageService {

	ChatMessageEntity save(ChatMessageEntity chatMessageEntity);

	List<ChatMessageEntity> findRoomById(Long roomId);
}
