package com.nxhu.pomomate.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.nxhu.pomomate.dto.JoinRoomRequest;
import com.nxhu.pomomate.persistence.entity.RoomEntity;
import com.nxhu.pomomate.persistence.repository.RoomRepository;
import com.nxhu.pomomate.service.RoomService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RoomServiceImpl implements RoomService {

	private final RoomRepository roomRepository;

	@Autowired
	private BCryptPasswordEncoder passwordEncoder;

	@Override
	public RoomEntity save(RoomEntity roomEntity) {
		if (!roomEntity.isPublic() && roomEntity.getPassword() != null) {
			roomEntity.setPassword(passwordEncoder.encode(roomEntity.getPassword()));
		}
		return roomRepository.save(roomEntity);

//		RoomResponse response = new RoomResponse(
//				room.getTitle(),
//				room.getDescription(),
//				room.getTag(),
//				room.isPublic());
//		
//		return response;
	}

	@Override
	public List<RoomEntity> findAllRoomResponses() {
		return roomRepository.findAll();

//		return roomEntities.stream()
//				.map(room -> new RoomResponse(
//						room.getTitle(),
//						room.getDescription(),
//						room.getTag(),
//						room.isPublic()
//						))
//				.collect(Collectors.toList());
	}

	@Override
	public void deleteRoomById(Long id) {
		RoomEntity found = roomRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Room Not Found"));

		roomRepository.deleteById(found.getId());
	}

	@Override
	public RoomEntity joinRoom(JoinRoomRequest joinRoomRequest) {
		RoomEntity room = roomRepository.findById(joinRoomRequest.getId())
				.orElseThrow(() -> new RuntimeException("Sala no encontrada"));
		
		if (!room.isPublic()) {
			if (joinRoomRequest.getPassword() == null || !passwordEncoder.matches(joinRoomRequest.getPassword(), room.getPassword())) {
				throw new RuntimeException("Contraseña incorrecta");
			}
		}
		
		return room;
	}

}
