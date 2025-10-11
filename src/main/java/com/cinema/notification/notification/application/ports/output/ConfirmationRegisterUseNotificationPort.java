package com.cinema.notification.notification.application.ports.output;


import com.cinema.notification.notification.application.usecase.UserCodeCaseDto;

public interface ConfirmationRegisterUseNotificationPort {
    void notifyConfirmRegister(UserCodeCaseDto user);
}
