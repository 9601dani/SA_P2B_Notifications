package com.cinema.notification.notification.application.usecase.confirmcode;

import lombok.Builder;

@Builder(toBuilder = true)
public record UserCodeCaseDto(
        String fullName,
        String code,
        String email
) {
}
