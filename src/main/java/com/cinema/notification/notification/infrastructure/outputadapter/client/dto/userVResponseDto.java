package com.cinema.notification.notification.infrastructure.outputadapter.client.dto;

import lombok.Data;

import java.time.Instant;
import java.util.UUID;

@Data
public class userVResponseDto {
    private UUID id;
    private String email;
    private String fullName;
    private Long roleId;
    private Boolean status;
    private Instant createdAt;
    private Instant updatedAt;

    public userVResponseDto(UUID id, String email, String fullName, Long roleId, Boolean status) {
        this.id = id;
        this.email = email;
        this.fullName = fullName;
        this.roleId = roleId;
        this.status = status;
    }
}

