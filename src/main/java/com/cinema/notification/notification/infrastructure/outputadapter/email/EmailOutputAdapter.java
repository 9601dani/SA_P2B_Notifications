package com.cinema.notification.notification.infrastructure.outputadapter.email;



import com.cinema.notification.common.infrastructure.exception.RequestConflictException;
import com.cinema.notification.notification.application.ports.output.ConfirmationRegisterUseNotificationPort;
import com.cinema.notification.notification.application.ports.output.NotificationBillOutputPort;
import com.cinema.notification.notification.application.ports.output.NotificationNewPromotionCustomersOutputPort;
import com.cinema.notification.notification.application.ports.output.newshowtime.NotificationNewShowTimeCustomersOutputPort;
import com.cinema.notification.notification.application.ports.output.RenderTemplate;
import com.cinema.notification.notification.application.usecase.bill.BillData;
import com.cinema.notification.notification.application.usecase.confirmcode.UserCodeCaseDto;
import com.cinema.notification.notification.application.usecase.newpromotion.NewPromotionCaseDto;
import com.cinema.notification.notification.application.usecase.newshowtime.NewShowTimeCaseDto;
import jakarta.mail.MessagingException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Map;


@Component
@RequiredArgsConstructor
public class EmailOutputAdapter implements ConfirmationRegisterUseNotificationPort, NotificationNewShowTimeCustomersOutputPort,
        NotificationNewPromotionCustomersOutputPort, NotificationBillOutputPort {

    private final SendEmail sendEmail;
    private final RenderTemplate renderTemplate;

    @Override
    public void notifyConfirmRegister(UserCodeCaseDto user) {
        String code = user.code();
        Map<String, Object> templateVariables = Map.of("code", code.toCharArray(), "user", user);
        String confirmationHtml = renderTemplate.renderTemplate("sign-up-confirmation", templateVariables);
        try {
            sendEmail.sendHtmlEmail("APP-CINEMA-GT", user.email(),
                    "Confirmacion de usuario en cinema-GT", confirmationHtml);
        } catch (MessagingException e) {
            throw new RequestConflictException("No se pudo enviar el correo de confirmacion");
        }
    }

    @Override
    public void notifyNewShowTimeCustomers(NewShowTimeCaseDto showTimeDto) {
        Map<String, Object> templateVariables = Map.of("showTime", showTimeDto);
        String newShotTimeHtml = renderTemplate.renderTemplate("new-show-time", templateVariables);

        try {
            sendEmail.sendHtmlEmail("APP-CINEMA-GT", showTimeDto.userEmail(),
                    "Nueva Funcion cinema-GT", newShotTimeHtml);
        } catch (MessagingException e) {
            throw new RequestConflictException("No se pudo enviar la notificacion de la nueva funcion");
        }
    }

    @Override
    public void notifyNewPromotionCustomers(NewPromotionCaseDto promotionDto) {
        Map<String, Object> templateVariables = Map.of("promotion", promotionDto);
        String newShotTimeHtml = renderTemplate.renderTemplate("new-promotion", templateVariables);
        try {
            sendEmail.sendHtmlEmail("APP-CINEMA-GT", promotionDto.userEmail().trim(),
                    "Nueva Promocion la aplicacion de cinema-GT", newShotTimeHtml);
        } catch (Exception e) {
            throw new RequestConflictException("No se pudo enviar la notificacion de la nueva promocion");
        }
    }

    @Override
    public void notifyBill(BillData billData) {
        Map<String, Object> templateVariables = Map.of("billData", billData);
        String newBillHtml = renderTemplate.renderTemplate("bill", templateVariables);
        try {
            sendEmail.sendHtmlEmail("APP-CINEMA-GT", billData.userEmail().trim(),
                    "Factura de Transaccion cinema-GT", newBillHtml);
        } catch (Exception e) {
            throw new RequestConflictException("No se pudo enviar la notificacion de la factura");
        }
    }
}
