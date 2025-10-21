package com.cinema.notification.notification.application.usecase.newshowtime;

import lombok.Builder;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Builder(toBuilder = true)
public record NewShowTimeCaseDto(
        UUID id,
        UUID roomId,
        BigDecimal price,
        UUID movieId,
        LocalDateTime startTime,
        LocalDateTime endTime,
        String nameCinema,
        String nameMovie,
        Integer durationMinutes,
        String nameRoom,
        String urlImageMovie,
        String userEmail
) {

    public NewShowTimeCaseDto addEmail(String email) {
        return NewShowTimeCaseDto.builder()
                .price(price)
                .nameRoom(nameRoom)
                .nameCinema(nameCinema)
                .nameMovie(nameMovie)
                .urlImageMovie(urlImageMovie)
                .durationMinutes(durationMinutes)
                .startTime(startTime)
                .userEmail(email)
                .build();
    }
}
