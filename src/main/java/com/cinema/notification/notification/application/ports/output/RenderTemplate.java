package com.cinema.notification.notification.application.ports.output;

import java.util.Map;

public interface RenderTemplate {
    String renderTemplate(String templateName, Map<String, Object> variables);
}
