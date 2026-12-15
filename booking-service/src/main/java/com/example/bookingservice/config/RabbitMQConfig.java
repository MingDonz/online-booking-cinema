
package com.example.bookingservice.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    @Value("${app.rabbitmq.exchange}")
    private String exchangeName;

    @Value("${app.rabbitmq.queue}")
    private String queueName;

    @Value("${app.rabbitmq.routing-key}")
    private String routingKey;

    // Khai bao Exchange
    @Bean
    public DirectExchange bookingExchange() {
        return new DirectExchange(exchangeName);
    }

    // Khai bao Queue
    @Bean
    public Queue bookingNotificationQueue() {
        return new Queue(queueName, true);
    }

    // Lien ket Queue va Exchange
    @Bean
    public Binding bookingBinding() {
        return BindingBuilder
                .bind(bookingNotificationQueue())
                .to(bookingExchange())
                .with(routingKey);
    }

    // Chuyen doi Message sang JSON
    @Bean
    public Jackson2JsonMessageConverter jsonConverter() {
        return new Jackson2JsonMessageConverter(
                "com.example.bookingservice.dto");
    }
}
