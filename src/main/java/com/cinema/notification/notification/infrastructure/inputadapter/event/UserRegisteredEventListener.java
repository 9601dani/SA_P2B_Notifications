package com.cinema.notification.notification.infrastructure.inputadapter.event;

import com.cinema.notification.notification.application.ports.input.NotificationCodeConfirmUserRegisterInputPort;
import com.cinema.notification.notification.application.usecase.confirmcode.UserCodeCaseDto;
import lombok.RequiredArgsConstructor;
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
//        System.out.println("Información enviada: " + payload);

        try{
            UserCodeCaseDto userDto = UserCodeCaseDto.builder()
                    .fullName((String) payload.get("username"))
                    .code((String) payload.get("code"))
                    .email((String) payload.get("email"))
                    .build();

            notificationUseCase.notifyConfirmRegister(userDto);
        }catch (Exception e){
            System.out.println("Error al procesar la notificación de registro de usuario: " + e.getMessage());
        }

//        System.out.println("Procesando notificación para: " + userDto.email());
    }
}
