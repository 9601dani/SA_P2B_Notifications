package com.cinema.notification.notification.application.ports.output.newshowtime;

import com.cinema.notification.notification.infrastructure.outputadapter.client.dto.newshowtime.UserResponseDto;

import java.util.List;

public interface ListAllUserCustomersOutputPort {
    List<UserResponseDto> listAllCustomers();
}
