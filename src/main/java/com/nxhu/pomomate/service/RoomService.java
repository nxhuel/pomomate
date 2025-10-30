package com.nxhu.pomomate.service;

import java.util.List;

import com.nxhu.pomomate.dto.JoinRoomRequest;
import com.nxhu.pomomate.persistence.entity.RoomEntity;

public interface RoomService {

	RoomEntity save(RoomEntity roomEntity);
	
	List<RoomEntity> findAllRoomResponses();
	
	RoomEntity joinRoom(JoinRoomRequest joinRoomRequest);
	
	void deleteRoomById(Long id);
}
