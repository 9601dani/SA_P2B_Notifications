package com.cinema.notification.notification.application.ports.output;

import jakarta.mail.MessagingException;

import java.io.File;

public interface SendHtmlEmail {
    void sendHtmlEmail(String companyName, String toEmail, String subject, String htmlContent, File... attachments)
            throws MessagingException;
}
