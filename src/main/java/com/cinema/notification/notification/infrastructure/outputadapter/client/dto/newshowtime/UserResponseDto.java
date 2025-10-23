package com.cinema.notification.notification.infrastructure.outputadapter.client.dto.newshowtime;

import lombok.Builder;

import java.util.UUID;

@Builder(toBuilder = true)
public record UserResponseDto(
        UUID id,
        String email,
        String roleName,
         String fullName,
        boolean active
) {
}
