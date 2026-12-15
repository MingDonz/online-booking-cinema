
package com.example.bookingservice.publisher;

import com.example.bookingservice.dto.BookingCreatedEvent;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.amqp.AmqpException;
import org.springframework.amqp.core.MessageDeliveryMode;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

@Component
public class BookingEventPublisher {

    private static final Logger log = LoggerFactory.getLogger(BookingEventPublisher.class);

    private final RabbitTemplate rabbitTemplate;

    @Value("${app.rabbitmq.exchange}")
    private String exchange;

    @Value("${app.rabbitmq.routing-key}")
    private String routingKey;

    public BookingEventPublisher(
            RabbitTemplate rabbitTemplate) {

        this.rabbitTemplate = rabbitTemplate;
    }

    // Chi gui Message sau khi database commit thanh cong
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void publishBookingCreated(
            BookingCreatedEvent event) {

        try {

            rabbitTemplate.convertAndSend(
                    exchange,
                    routingKey,
                    event,
                    message -> {
                        message.getMessageProperties()
                                .setDeliveryMode(
                                        MessageDeliveryMode.PERSISTENT);

                        return message;
                    });

            log.info(
                    "Published booking event: {}",
                    event.bookingId());

        } catch (AmqpException ex) {

            log.error(
                    "Cannot publish booking event: {}",
                    event.bookingId(),
                    ex);
        }
    }
}
