package com.cinema.notification.notification.infrastructure.outputadapter.email;



import com.cinema.notification.common.infrastructure.exception.RequestConflictException;
import com.cinema.notification.notification.application.ports.output.ConfirmationRegisterUseNotificationPort;
import com.cinema.notification.notification.application.ports.output.RenderTemplate;
import com.cinema.notification.notification.application.usecase.UserCodeCaseDto;
import jakarta.mail.MessagingException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Map;


@Component
@RequiredArgsConstructor
public class EmailOutputAdapter implements ConfirmationRegisterUseNotificationPort {

    private final SendEmail sendEmail;
    private final RenderTemplate renderTemplate;

    @Override
    public void notifyConfirmRegister(UserCodeCaseDto user) {
        String code = user.code();
        Map<String, Object> templateVariables = Map.of("code", code.toCharArray(), "user", user);
        String confirmationHtml = renderTemplate.renderTemplate("sign-up-confirmation", templateVariables);
        try {
            sendEmail.sendHtmlEmail("CINEMA-GT", user.email(),
                    "Confirmacion de usuario en cinema-GT", confirmationHtml);
        } catch (MessagingException e) {
            throw new RequestConflictException("No se pudo enviar el correo de confirmacion");
        }
    }
}
