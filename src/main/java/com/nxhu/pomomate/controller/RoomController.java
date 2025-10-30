package com.nxhu.pomomate.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nxhu.pomomate.dto.JoinRoomRequest;
import com.nxhu.pomomate.persistence.entity.RoomEntity;
import com.nxhu.pomomate.service.RoomService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/room")
@RequiredArgsConstructor
@CrossOrigin("*")
public class RoomController {
	
	private final RoomService roomService;
	
	@PostMapping
	public ResponseEntity<RoomEntity> saveRoom(@RequestBody RoomEntity roomEntity) {
		RoomEntity response = roomService.save(roomEntity);
		return new ResponseEntity<RoomEntity>(response, HttpStatus.CREATED);
	}
	
	@PostMapping("/join")
    public ResponseEntity<RoomEntity> joinRoom(@RequestBody JoinRoomRequest request) {
        RoomEntity response = roomService.joinRoom(request);
        return ResponseEntity.ok(response);
    }
	
	@GetMapping
	public ResponseEntity<List<RoomEntity>> findAllRooms() {
		List<RoomEntity> responses = roomService.findAllRoomResponses();
		return new ResponseEntity<List<RoomEntity>>(responses, HttpStatus.OK);
	}
	
	@DeleteMapping("{id}")
	public ResponseEntity<String> deleteRoomById(@PathVariable Long id) {
		roomService.deleteRoomById(id);
		return new ResponseEntity<String>("Room successfully deleted", HttpStatus.OK);
	}
}
