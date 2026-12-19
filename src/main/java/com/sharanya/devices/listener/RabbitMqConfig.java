package com.sharanya.devices.listener;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.QueueBuilder;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMqConfig {

    @Bean
    public DirectExchange deviceEventsExchange() {
        return new DirectExchange("device-events.exchange", true, false);
    }

    @Bean
    public Queue deviceEventsQueue() {
        return QueueBuilder.durable("device-events.created").build();
    }

    @Bean
    public Binding deviceEventsBinding(
            Queue deviceEventsQueue,
            DirectExchange deviceEventsExchange
    ) {
        return BindingBuilder.bind(deviceEventsQueue)
                .to(deviceEventsExchange)
                .with("device.event.created");
    }

    @Bean
    public MessageConverter messageConverter() {
        return new Jackson2JsonMessageConverter();
    }
}
