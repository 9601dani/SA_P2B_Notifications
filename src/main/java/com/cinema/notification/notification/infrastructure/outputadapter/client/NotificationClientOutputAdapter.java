package com.cinema.notification.notification.infrastructure.outputadapter.client;

import com.cinema.notification.common.infrastructure.exception.ExternalServiceException;
import com.cinema.notification.notification.application.ports.output.FindingUserByIdOutputPort;
import com.cinema.notification.notification.application.ports.output.newshowtime.FindCinemaByIdOutputPort;
import com.cinema.notification.notification.application.ports.output.newshowtime.FindMovieByIdOutputPort;
import com.cinema.notification.notification.application.ports.output.newshowtime.FindRoomByIdOutputPort;
import com.cinema.notification.notification.application.ports.output.newshowtime.ListAllUserCustomersOutputPort;
import com.cinema.notification.notification.infrastructure.outputadapter.client.dto.newshowtime.CinemaResponseDto;
import com.cinema.notification.notification.infrastructure.outputadapter.client.dto.newshowtime.MovieResponseDto;
import com.cinema.notification.notification.infrastructure.outputadapter.client.dto.newshowtime.RoomResponseDto;
import com.cinema.notification.notification.infrastructure.outputadapter.client.dto.newshowtime.UserResponseDto;
import com.cinema.notification.notification.infrastructure.outputadapter.client.dto.userVResponseDto;
import com.cinema.notification.notification.infrastructure.outputadapter.client.rest.CinemaResClient;
import com.cinema.notification.notification.infrastructure.outputadapter.client.rest.IdentityRestClient;
import com.cinema.notification.notification.infrastructure.outputadapter.client.rest.MovieRestClient;
import feign.FeignException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class NotificationClientOutputAdapter implements FindMovieByIdOutputPort, FindRoomByIdOutputPort, FindCinemaByIdOutputPort,
        ListAllUserCustomersOutputPort, FindingUserByIdOutputPort {

    private final MovieRestClient movieRestClient;
    private final CinemaResClient cinemaResClient;
    private final IdentityRestClient identityRestClient;


    @Override
    public MovieResponseDto findById(UUID id) {
        try {
            return movieRestClient.findMovieById(id);
        }catch (FeignException e) {
            e.getStackTrace();
            throw new ExternalServiceException("No se pudo obtener la pelicula para la notificacion.");
        }
    }


    @Override
    public RoomResponseDto findRoomById(UUID id) {
        try {
            return cinemaResClient.findRoomById(id);
        }catch (FeignException e) {
            e.getStackTrace();
            throw new ExternalServiceException("No se pudo obtener la sala para la notificacion.");
        }
    }

    @Override
    public CinemaResponseDto findCinemaById(UUID id) {
        try {
            return cinemaResClient.findCinemaById(id);
        }catch (FeignException e) {
            e.getStackTrace();
            throw new ExternalServiceException("No se pudo obtener el cine para la notificacion.");
        }
    }

    @Override
    public List<UserResponseDto> listAllCustomers() {
        try {
            return identityRestClient.listAllCustomers();
        }catch (FeignException e) {
            e.getStackTrace();
            throw new ExternalServiceException("No se pudo obtener a los clientes para notificarles la nueva funcion.");
        }
    }

    @Override
    public userVResponseDto findUserById(UUID id) {
        try {
            return identityRestClient.getUserById(id);
        }catch (FeignException e) {
            throw new ExternalServiceException("No se pudo obtener el email del usuario.");
        }
    }
}
