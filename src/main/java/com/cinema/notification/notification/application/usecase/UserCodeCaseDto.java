package com.cinema.notification.notification.application.usecase;

import lombok.Builder;

@Builder(toBuilder = true)
public record UserCodeCaseDto(
        String fullName,
        String code,
        String email
) {
}
