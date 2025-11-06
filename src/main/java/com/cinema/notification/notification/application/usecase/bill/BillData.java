package com.cinema.notification.notification.application.usecase.bill;

import lombok.Builder;

import java.math.BigDecimal;
import java.util.UUID;


@Builder(toBuilder = true)
public record BillData(
        String ownerType,
        UUID ownerId,
        BigDecimal amount,
        String transactionType,
        String description,
        String transactionDate,
        String userName,
        boolean isCinema,
        String cinemaName,
        String userEmail
) {

}
