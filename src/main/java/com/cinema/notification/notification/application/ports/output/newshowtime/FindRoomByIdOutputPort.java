package com.cinema.notification.notification.application.ports.output.newshowtime;

import com.cinema.notification.notification.infrastructure.outputadapter.client.dto.newshowtime.RoomResponseDto;

import java.util.UUID;

public interface FindRoomByIdOutputPort {
    RoomResponseDto findRoomById(UUID id);
}
