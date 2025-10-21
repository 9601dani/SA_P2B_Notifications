package com.cinema.notification.notification.application.ports.output.newshowtime;

import com.cinema.notification.notification.application.usecase.newshowtime.NewShowTimeCaseDto;

public interface NotificationNewShowTimeCustomersOutputPort {
    void notifyNewShowTimeCustomers(NewShowTimeCaseDto showTimeDto);
}
