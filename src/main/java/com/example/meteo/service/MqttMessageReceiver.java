
package com.example.meteo.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.integration.annotation.ServiceActivator;
import org.springframework.integration.mqtt.support.MqttHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Component;

@Component
public class MqttMessageReceiver {

    private static final Logger logger =
            LoggerFactory.getLogger(MqttMessageReceiver.class);

    @ServiceActivator(inputChannel = "mqttInputChannel")
    public void receiveMessage(
            String payload,
            @Header(MqttHeaders.RECEIVED_TOPIC) String topic) {

        logger.info("========== MESSAGE MQTT REÇU ==========");
        logger.info("Topic : {}", topic);
        logger.info("Données : {}", payload);
        logger.info("=======================================");
    }
}
