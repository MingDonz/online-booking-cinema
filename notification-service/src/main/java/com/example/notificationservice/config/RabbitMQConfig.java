
package com.example.notificationservice.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.AmqpAdmin;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitAdmin;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationRunner;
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

    // Quan ly khai bao RabbitMQ
    @Bean
    public RabbitAdmin rabbitAdmin(
            ConnectionFactory connectionFactory) {

        RabbitAdmin admin = new RabbitAdmin(connectionFactory);
        admin.setAutoStartup(true);

        return admin;
    }

    // Tao Exchange
    @Bean
    public DirectExchange bookingExchange() {
        return new DirectExchange(exchangeName, true, false);
    }

    // Tao Durable Queue
    @Bean
    public Queue bookingNotificationQueue() {
        return new Queue(queueName, true);
    }

    // Lien ket Exchange va Queue
    @Bean
    public Binding bookingBinding() {
        return BindingBuilder
                .bind(bookingNotificationQueue())
                .to(bookingExchange())
                .with(routingKey);
    }

    // Chuyen doi JSON
    @Bean
    public Jackson2JsonMessageConverter jsonConverter() {
        return new Jackson2JsonMessageConverter(
                "com.example.notificationservice.dto");
    }

    // Khoi tao RabbitMQ khi ung dung chay
    @Bean
    public ApplicationRunner initializeRabbitMQ(AmqpAdmin admin) {

        return args -> {

            admin.declareExchange(bookingExchange());

            admin.declareQueue(bookingNotificationQueue());

            admin.declareBinding(bookingBinding());

            System.out.println("RabbitMQ initialized successfully!");

            System.out.println("Exchange: " + exchangeName);

            System.out.println("Queue: " + queueName);

            System.out.println("Routing Key: " + routingKey);
        };
    }
}
