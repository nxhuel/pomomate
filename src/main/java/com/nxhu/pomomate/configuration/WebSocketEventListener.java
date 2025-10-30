package com.nxhu.pomomate.configuration;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.messaging.SessionDisconnectEvent;

import com.nxhu.pomomate.service.RoomService;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class WebSocketEventListener {

    private final Map<Long, Set<String>> connectedUsersByRoom = new ConcurrentHashMap<>();

	private final RoomService roomService;

    public void addUserToRoom(Long roomId, String sessionId) {
        connectedUsersByRoom
            .computeIfAbsent(roomId, k -> ConcurrentHashMap.newKeySet())
            .add(sessionId);
    }

    @EventListener
    public void handleSessionDisconnect(SessionDisconnectEvent event) {
        String sessionId = event.getSessionId();

        for (Long roomId : new HashSet<>(connectedUsersByRoom.keySet())) {
            Set<String> sessions = connectedUsersByRoom.get(roomId);
            if (sessions != null) {
                sessions.remove(sessionId);

                if (sessions.isEmpty()) {
                    connectedUsersByRoom.remove(roomId); // eliminamos del map
                    roomService.deleteRoomById(roomId); // eliminamos de DB
                    System.out.println("Sala " + roomId + " eliminada porque no hay usuarios");
                }
            }
        }
    }
}
