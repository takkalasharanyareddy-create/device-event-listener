package com.sharanya.devices.listener;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class DeviceEventListener {

    private static final Logger log =
            LoggerFactory.getLogger(DeviceEventListener.class);

    @RabbitListener(queues = "device-events.created")
    public void listen(String payload) {
        log.info("Received device event: {}", payload);
    }
}
