package com.cinema.notification.notification.infrastructure.inputadapter.event;

import com.cinema.notification.notification.application.ports.input.NotificationNewPromotionCustomersInputPort;
import com.cinema.notification.notification.application.usecase.newpromotion.NewPromotionCaseDto;
import com.cinema.notification.notification.application.usecase.newshowtime.NewShowTimeCaseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Map;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class NewPromotionEventListener {

    private final NotificationNewPromotionCustomersInputPort notificationNewPromotionCustomersInputPort;

    @RabbitListener(queues = "${rabbitmq.queues.promotion_created_notify}")
    public void handleNewShowTime(Map<String, Object> payload) {
        try {
            NewPromotionCaseDto newPromotionCaseDto = NewPromotionCaseDto.builder()
                    .cinemaId(UUID.fromString(payload.get("cinemaId").toString()))
                    .targetId(UUID.fromString(payload.get("targetId").toString()))
                    .targetType(payload.get("targetType").toString())
                    .title(payload.get("title").toString())
                    .description(payload.get("description").toString())
                    .discountPercentage(new BigDecimal(payload.get("discountPercentage").toString()))
                    .startDate(LocalDate.parse((String) payload.get("startDate")))
                    .endDate(LocalDate.parse((String) payload.get("endDate")))
                    .build();

            notificationNewPromotionCustomersInputPort.notifyNewPromotionCustomers(newPromotionCaseDto);
        } catch (Exception e){
            System.out.println("Error al crear la promocion: " + e.getMessage());
            //TODO: usar loggers
        }
    }
}
