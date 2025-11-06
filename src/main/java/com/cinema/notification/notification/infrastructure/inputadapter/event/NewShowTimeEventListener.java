package com.cinema.notification.notification.infrastructure.inputadapter.event;


import com.cinema.notification.notification.application.ports.input.NotificationNewShowTimeCustomersInputPort;
import com.cinema.notification.notification.application.usecase.newshowtime.NewShowTimeCaseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Map;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class NewShowTimeEventListener {

    private final NotificationNewShowTimeCustomersInputPort notificationNewShowTimeCustomersInputPort;

    @RabbitListener(queues = "${rabbitmq.queues.showTime_created_notify}")
    public void handleNewShowTime(Map<String, Object> payload) {
        try{
            NewShowTimeCaseDto newShowDto = NewShowTimeCaseDto.builder()
                    .price(new BigDecimal(payload.get("price").toString()))
                    .roomId(UUID.fromString(payload.get("roomId").toString()))
                    .movieId(UUID.fromString(payload.get("movieId").toString()))
                    .startTime(LocalDateTime.parse((String) payload.get("startTime")))
                    .build();

            notificationNewShowTimeCustomersInputPort.notifyNewShowTimeCustomers(newShowDto);
        }catch (Exception e){
            System.out.println("Error al procesar el nuevo showtime: " + e.getMessage());
        }

    }
}
