package com.cinema.notification.notification.application.ports.input;

import com.cinema.notification.notification.application.usecase.newshowtime.NewShowTimeCaseDto;

public interface NotificationNewShowTimeCustomersInputPort {
    void notifyNewShowTimeCustomers(NewShowTimeCaseDto showTimeDto);
}
