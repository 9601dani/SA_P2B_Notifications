package com.cinema.notification.notification.config;
import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {

    // === USER ===
    @Value("${rabbitmq.exchange.user:user.exchange}")
    private String userExchange;

    @Value("${rabbitmq.routing.registered:user.registered}")
    private String userRegisteredRoutingKey;

    @Value("${rabbitmq.queues.user_register_confirm:user.registered.queue}")
    private String userRegisterQueue;

    // === SHOWTIME ===
    @Value("${rabbitmq.exchange.showTime:showTime.exchange}")
    private String showTimeExchange;

    @Value("${rabbitmq.routing.showTime_created:showTime.created}")
    private String showTimeCreatedRoutingKey;

    @Value("${rabbitmq.queues.showTime_created_notify:showTime.created.queue}")
    private String showTimeCreatedQueue;

    // === PROMOTION ===
    @Value("${rabbitmq.exchange.promotion:promotion.exchange}")
    private String promotionExchange;

    @Value("${rabbitmq.routing.promotion_created:promotion.created}")
    private String promotionCreatedRoutingKey;

    @Value("${rabbitmq.queues.promotion_created_notify:promotion.created.queue}")
    private String promotionCreatedQueue;

    // === USER CONFIGURATION ===
    @Bean
    public TopicExchange userExchange() {
        return new TopicExchange(userExchange, true, false);
    }

    @Bean
    public Queue userRegisterQueue() {
        return new Queue(userRegisterQueue, true);
    }

    @Bean
    public Binding userBinding(Queue userRegisterQueue, TopicExchange userExchange) {
        return BindingBuilder.bind(userRegisterQueue)
                .to(userExchange)
                .with(userRegisteredRoutingKey);
    }

    // === SHOWTIME CONFIGURATION ===
    @Bean
    public TopicExchange showTimeExchange() {
        return new TopicExchange(showTimeExchange, true, false);
    }

    @Bean
    public Queue showTimeCreatedQueue() {
        return new Queue(showTimeCreatedQueue, true);
    }

    @Bean
    public Binding showTimeBinding(Queue showTimeCreatedQueue, TopicExchange showTimeExchange) {
        return BindingBuilder.bind(showTimeCreatedQueue)
                .to(showTimeExchange)
                .with(showTimeCreatedRoutingKey);
    }

    // === PROMOTION CONFIGURATION ===
    @Bean
    public TopicExchange promotionExchange() {
        return new TopicExchange(promotionExchange, true, false);
    }

    @Bean
    public Queue promotionCreatedQueue() {
        return new Queue(promotionCreatedQueue, true);
    }

    @Bean
    public Binding promotionBinding(Queue promotionCreatedQueue, TopicExchange promotionExchange) {
        return BindingBuilder.bind(promotionCreatedQueue)
                .to(promotionExchange)
                .with(promotionCreatedRoutingKey);
    }

    // === COMMON ===
    @Bean
    public Jackson2JsonMessageConverter jackson2JsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }

    @Bean
    public RabbitTemplate rabbitTemplate(ConnectionFactory connectionFactory,
                                         Jackson2JsonMessageConverter converter) {
        RabbitTemplate rabbitTemplate = new RabbitTemplate(connectionFactory);
        rabbitTemplate.setMessageConverter(converter);
        return rabbitTemplate;
    }
}

