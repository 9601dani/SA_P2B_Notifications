package com.cinema.notification.notification.application.usecase.newshowtime;

import com.cinema.notification.common.application.annotations.UseCase;
import com.cinema.notification.notification.application.ports.input.NotificationNewShowTimeCustomersInputPort;
import com.cinema.notification.notification.application.ports.output.newshowtime.*;
import com.cinema.notification.notification.infrastructure.outputadapter.client.dto.newshowtime.CinemaResponseDto;
import com.cinema.notification.notification.infrastructure.outputadapter.client.dto.newshowtime.MovieResponseDto;
import com.cinema.notification.notification.infrastructure.outputadapter.client.dto.newshowtime.RoomResponseDto;
import com.cinema.notification.notification.infrastructure.outputadapter.client.dto.newshowtime.UserResponseDto;
import lombok.RequiredArgsConstructor;

import java.util.List;

@UseCase
@RequiredArgsConstructor
public class NotificationNewShowTimeCustomersUseCase implements NotificationNewShowTimeCustomersInputPort {

    private final NotificationNewShowTimeCustomersOutputPort notificationNewShowTimeCustomersOutputPort;
    private final FindMovieByIdOutputPort findMovieByIdOutputPort;
    private final FindRoomByIdOutputPort findRoomByIdOutputPort;
    private final FindCinemaByIdOutputPort findCinemaByIdOutputPort;
    private final ListAllUserCustomersOutputPort listAllUserCustomersOutputPort;

    @Override
    public void notifyNewShowTimeCustomers(NewShowTimeCaseDto showTimeDto) {
        //obtener datos del room
        RoomResponseDto room = findRoomByIdOutputPort.findRoomById(showTimeDto.roomId());

        // obtener datos del cinema
        CinemaResponseDto cinema = findCinemaByIdOutputPort.findCinemaById(room.cinemaId());

        // obtener datos movie
        MovieResponseDto movie = findMovieByIdOutputPort.findById(showTimeDto.movieId());

        // datos de todos los customers
        List<UserResponseDto> customers = listAllUserCustomersOutputPort.listAllCustomers();

        String urlMovie = "https://storage.googleapis.com/sa_bucket_p2/"+movie.posterUrl();

        // agregar datos faltantes
        NewShowTimeCaseDto notifShow = NewShowTimeCaseDto.builder()
                .price(showTimeDto.price())
                .nameRoom(room.name())
                .nameCinema(cinema.name())
                .nameMovie(movie.title())
                .urlImageMovie(urlMovie)
                .durationMinutes(movie.durationMinutes())
                .startTime(showTimeDto.startTime())
                .build();

        // enviar a todos los customers la notificacion
        customers.stream()
                .map(customer -> notifShow.addEmail(customer.email()))
                .forEach(notificationNewShowTimeCustomersOutputPort::notifyNewShowTimeCustomers);


    }
}
