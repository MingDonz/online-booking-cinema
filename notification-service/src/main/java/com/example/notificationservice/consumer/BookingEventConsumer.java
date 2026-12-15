
package com.example.notificationservice.consumer;

import com.example.notificationservice.dto.BookingCreatedEvent;
import com.example.notificationservice.service.NotificationService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class BookingEventConsumer {

    private static final Logger log = LoggerFactory.getLogger(BookingEventConsumer.class);

    private final NotificationService notificationService;

    public BookingEventConsumer(
            NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @RabbitListener(queues = "${app.rabbitmq.queue}", messageConverter = "jsonConverter")
    public void receiveBookingCreated(
            BookingCreatedEvent event) {

        log.info("Received booking event: {}",
                event.bookingId());

        notificationService.createNotification(event);

        log.info("Processed notification for booking: {}",
                event.bookingId());
    }
}
