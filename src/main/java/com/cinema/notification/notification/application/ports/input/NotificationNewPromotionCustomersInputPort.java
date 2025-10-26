package com.cinema.notification.notification.application.ports.input;

import com.cinema.notification.notification.application.usecase.newpromotion.NewPromotionCaseDto;

public interface NotificationNewPromotionCustomersInputPort {
    void notifyNewPromotionCustomers(NewPromotionCaseDto promotionDto);
}
