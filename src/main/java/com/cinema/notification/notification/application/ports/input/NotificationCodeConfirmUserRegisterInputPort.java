package com.cinema.notification.notification.application.ports.input;

import com.cinema.notification.notification.application.usecase.confirmcode.UserCodeCaseDto;

public interface NotificationCodeConfirmUserRegisterInputPort {
    void notifyConfirmRegister(UserCodeCaseDto user);
}
