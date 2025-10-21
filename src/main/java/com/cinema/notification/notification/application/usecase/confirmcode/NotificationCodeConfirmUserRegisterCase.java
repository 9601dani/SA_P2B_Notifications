package com.cinema.notification.notification.application.usecase.confirmcode;

import com.cinema.notification.common.application.annotations.UseCase;
import com.cinema.notification.notification.application.ports.input.NotificationCodeConfirmUserRegisterInputPort;
import com.cinema.notification.notification.application.ports.output.ConfirmationRegisterUseNotificationPort;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;

@UseCase
@Validated
@RequiredArgsConstructor
public class NotificationCodeConfirmUserRegisterCase implements NotificationCodeConfirmUserRegisterInputPort {

    private final ConfirmationRegisterUseNotificationPort confirmationRegisterUseNotificationPort;

    @Override
    public void notifyConfirmRegister(UserCodeCaseDto user) {
        this.confirmationRegisterUseNotificationPort.notifyConfirmRegister(user);
    }
}
