package com.cinema.notification.notification.application.usecase.bill;

import com.cinema.notification.common.application.annotations.UseCase;
import com.cinema.notification.notification.application.ports.input.NotificationBillInputPort;
import com.cinema.notification.notification.application.ports.output.FindingUserByIdOutputPort;
import com.cinema.notification.notification.application.ports.output.NotificationBillOutputPort;
import com.cinema.notification.notification.application.ports.output.newshowtime.FindCinemaByIdOutputPort;
import com.cinema.notification.notification.infrastructure.outputadapter.client.dto.newshowtime.CinemaResponseDto;
import com.cinema.notification.notification.infrastructure.outputadapter.client.dto.userVResponseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;

import java.security.InvalidParameterException;

@UseCase
@Validated
@RequiredArgsConstructor
public class NotificationBillUseCase implements NotificationBillInputPort {

    private final FindingUserByIdOutputPort findingUserByIdOutputPort;
    private final FindCinemaByIdOutputPort findCinemaByIdOutputPort;
    private final NotificationBillOutputPort notificationBillOutputPort;

    @Override
    public void notifyBill(BillData billData) {
        String userEmail;
        String userName;
        String cinemaName = null;

        switch (billData.ownerType()) {

            case "user" -> {
                var user = findingUserByIdOutputPort.findUserById(billData.ownerId());
                userEmail = user.getEmail();
                userName = user.getFullName();
            }

            case "cinema" -> {
                var cinema = findCinemaByIdOutputPort.findCinemaById(billData.ownerId());
                var user = findingUserByIdOutputPort.findUserById(cinema.adminUserId());
                userEmail = user.getEmail();
                userName = user.getFullName();
                cinemaName = cinema.name();
            }

            default -> throw new InvalidParameterException(
                    "ownerType inválido para notificación de factura: " + billData.ownerType()
            );
        }

        BillData billSend = billData.toBuilder()
                .isCinema("cinema".equals(billData.ownerType()))
                .userEmail(userEmail)
                .userName(userName)
                .cinemaName(cinemaName)
                .build();

        notificationBillOutputPort.notifyBill(billSend);

    }
}
