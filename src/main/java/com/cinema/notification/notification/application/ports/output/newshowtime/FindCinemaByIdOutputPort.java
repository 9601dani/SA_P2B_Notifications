package com.cinema.notification.notification.application.ports.output.newshowtime;

import com.cinema.notification.notification.infrastructure.outputadapter.client.dto.newshowtime.CinemaResponseDto;

import java.util.UUID;

public interface FindCinemaByIdOutputPort {
    CinemaResponseDto findCinemaById(UUID id);
}
