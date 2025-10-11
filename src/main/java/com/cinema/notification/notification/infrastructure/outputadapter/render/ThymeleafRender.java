package com.cinema.notification.notification.infrastructure.outputadapter.render;

import com.cinema.notification.notification.application.ports.output.RenderTemplate;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.thymeleaf.context.Context;
import org.thymeleaf.spring6.SpringTemplateEngine;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class ThymeleafRender implements RenderTemplate {

    private final SpringTemplateEngine templateEngine;

    @Override
    public String renderTemplate(String templateName, Map<String, Object> variables) {
        Context context = new Context();
        context.setVariables(variables);

        return templateEngine.process(templateName, context);
    }
}
