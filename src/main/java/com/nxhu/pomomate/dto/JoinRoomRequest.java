package com.nxhu.pomomate.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class JoinRoomRequest {
    private Long id;
    private String password;

}
