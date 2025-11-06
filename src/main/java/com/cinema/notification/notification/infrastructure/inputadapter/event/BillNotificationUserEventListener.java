package com.cinema.notification.notification.infrastructure.inputadapter.event;

import com.cinema.notification.notification.application.ports.input.NotificationBillInputPort;
import com.cinema.notification.notification.application.usecase.bill.BillData;
import com.cinema.notification.notification.application.usecase.newpromotion.NewPromotionCaseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Map;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class BillNotificationUserEventListener {

    private final NotificationBillInputPort notificationBillInputPort;

    @RabbitListener(queues = "${rabbitmq.queues.billTransaction_created_notify}")
    public void handleBill(Map<String, Object> payload) {
        try {
            BillData billData = BillData.builder()
                    .ownerType(payload.get("ownerType").toString())
                    .ownerId(UUID.fromString(payload.get("ownerId").toString()))
                    .amount(new BigDecimal(payload.get("amount").toString()))
                    .transactionType(payload.get("transactionType").toString())
                    .description(payload.get("description").toString())
                    .transactionDate(payload.get("transactionDate").toString())
                    .build();
            notificationBillInputPort.notifyBill(billData);
        }catch (Exception e){
            System.out.println("Error al crear el wallet: " + e.getMessage());
        }

    }
}