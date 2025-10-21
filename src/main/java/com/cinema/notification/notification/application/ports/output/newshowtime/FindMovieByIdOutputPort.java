package com.cinema.notification.notification.application.ports.output.newshowtime;

import com.cinema.notification.notification.infrastructure.outputadapter.client.dto.newshowtime.MovieResponseDto;

import java.util.UUID;

public interface FindMovieByIdOutputPort {
    MovieResponseDto findById(UUID id);
}
