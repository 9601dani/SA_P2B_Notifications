package com.cinema.notification.notification.application.ports.output;

import com.cinema.notification.notification.infrastructure.outputadapter.client.dto.userVResponseDto;

import java.util.UUID;

public interface FindingUserByIdOutputPort {
    userVResponseDto findUserById(UUID id);
}
