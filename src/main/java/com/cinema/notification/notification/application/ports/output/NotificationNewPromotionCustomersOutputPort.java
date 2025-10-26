package com.cinema.notification.notification.application.ports.output;

import com.cinema.notification.notification.application.usecase.newpromotion.NewPromotionCaseDto;

public interface NotificationNewPromotionCustomersOutputPort {
    void notifyNewPromotionCustomers(NewPromotionCaseDto promotionDto);
}
