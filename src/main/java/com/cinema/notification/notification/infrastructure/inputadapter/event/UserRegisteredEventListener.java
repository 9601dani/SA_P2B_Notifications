package com.cinema.notification.notification.infrastructure.inputadapter.event;

import com.cinema.notification.notification.application.ports.input.NotificationCodeConfirmUserRegisterInputPort;
import com.cinema.notification.notification.application.usecase.UserCodeCaseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.annotation.Exchange;
import org.springframework.amqp.rabbit.annotation.Queue;
import org.springframework.amqp.rabbit.annotation.QueueBinding;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
@RequiredArgsConstructor
public class UserRegisteredEventListener {
    private final NotificationCodeConfirmUserRegisterInputPort notificationUseCase;

    // Solo necesitamos referenciar el nombre de la cola que ya fue declarada y vinculada en RabbitConfig.
    @RabbitListener(queues = "${rabbitmq.queues.user_register_confirm}")
    public void handleUserRegistered(Map<String, Object> payload) {
        System.out.println("Información enviada: " + payload);

        UserCodeCaseDto userDto = UserCodeCaseDto.builder()
                .fullName((String) payload.get("username"))
                .code((String) payload.get("codigo"))
                .email((String) payload.get("email"))
                .build();

        notificationUseCase.notifyConfirmRegister(userDto);
        System.out.println("Procesando notificación para: " + userDto.email());
    }
}
