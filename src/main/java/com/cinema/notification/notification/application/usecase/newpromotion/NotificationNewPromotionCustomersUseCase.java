package com.cinema.notification.notification.application.usecase.newpromotion;

import com.cinema.notification.common.application.annotations.UseCase;
import com.cinema.notification.notification.application.ports.input.NotificationNewPromotionCustomersInputPort;
import com.cinema.notification.notification.application.ports.output.NotificationNewPromotionCustomersOutputPort;
import com.cinema.notification.notification.application.ports.output.newshowtime.FindCinemaByIdOutputPort;
import com.cinema.notification.notification.application.ports.output.newshowtime.FindMovieByIdOutputPort;
import com.cinema.notification.notification.application.ports.output.newshowtime.FindRoomByIdOutputPort;
import com.cinema.notification.notification.application.ports.output.newshowtime.ListAllUserCustomersOutputPort;
import com.cinema.notification.notification.infrastructure.outputadapter.client.dto.newshowtime.CinemaResponseDto;
import com.cinema.notification.notification.infrastructure.outputadapter.client.dto.newshowtime.UserResponseDto;
import lombok.RequiredArgsConstructor;

import java.util.List;

@UseCase
@RequiredArgsConstructor
public class NotificationNewPromotionCustomersUseCase implements NotificationNewPromotionCustomersInputPort {

    private final NotificationNewPromotionCustomersOutputPort notificationNewPromotionCustomersOutputPort;
    private final FindMovieByIdOutputPort findMovieByIdOutputPort;
    private final FindRoomByIdOutputPort findRoomByIdOutputPort;
    private final ListAllUserCustomersOutputPort listAllUserCustomersOutputPort;
    private final FindCinemaByIdOutputPort findCinemaByIdOutputPort;

    @Override
    public void notifyNewPromotionCustomers(NewPromotionCaseDto promotionDto) {

        String imageUrl = "https://storage.googleapis.com/sa_bucket_p2/" ;
        String nameTarget = "";
        CinemaResponseDto cinemaResponseDto = findCinemaByIdOutputPort.findCinemaById(promotionDto.cinemaId());

        // datos de todos los customers
        List<UserResponseDto> customers = listAllUserCustomersOutputPort.listAllCustomers();

        if (promotionDto.targetType().equalsIgnoreCase("MOVIE")) {
            var movie = findMovieByIdOutputPort.findById(promotionDto.targetId());
            imageUrl += movie.posterUrl();
            nameTarget = movie.title();
        }

        if (promotionDto.targetType().equalsIgnoreCase("ROOM")) {
            var room = findRoomByIdOutputPort.findRoomById(promotionDto.targetId());
            imageUrl += room.imageUrl();
            nameTarget = room.name();
        }

        // enviar a un solo customer la notificacion
        if (promotionDto.targetType().equalsIgnoreCase("CLIENT")) {
            // obtener datos del customer en el list
            var customer = customers.stream()
                    .filter(c -> c.id().equals(promotionDto.targetId()))
                    .findFirst()
                    .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));

            // agregar datos faltantes
           NewPromotionCaseDto promotionSend = promotionDto.addData(imageUrl, customer.email().trim(), nameTarget, cinemaResponseDto.name(), customer.fullName());
            notificationNewPromotionCustomersOutputPort.notifyNewPromotionCustomers(promotionSend);
        }

        // enviar a todos los customers la notificacion
        if (!promotionDto.targetType().equalsIgnoreCase("CLIENT")) {
            String finalImageUrl = imageUrl;
            String finalNameTarget = nameTarget;
            customers.stream()
                    .map(customer -> promotionDto.addData(finalImageUrl, customer.email().trim(), finalNameTarget, cinemaResponseDto.name(), customer.fullName()))
                    .forEach(notificationNewPromotionCustomersOutputPort::notifyNewPromotionCustomers);
        }
    }
}
