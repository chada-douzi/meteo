
package com.example.meteo.service;

import java.util.Arrays;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.integration.mqtt.core.MqttPahoComponent;
import org.springframework.integration.mqtt.event.MqttConnectionFailedEvent;
import org.springframework.integration.mqtt.event.MqttSubscribedEvent;
import org.springframework.stereotype.Component;

@Component
public class MqttEventListener {

    private static final Logger logger =
            LoggerFactory.getLogger(MqttEventListener.class);

    @EventListener
    public void onMqttSubscribed(MqttSubscribedEvent event) {

        MqttPahoComponent source = event.getSourceAsType();

        logger.info("========== CONNEXION MQTT RÉUSSIE ==========");
        logger.info("Broker : {}",
                Arrays.toString(source.getConnectionInfo().getServerURIs()));
        logger.info("Adaptateur : {}", source.getBeanName());
        logger.info("Abonnement confirmé : {}", event.getMessage());
        logger.info("============================================");
    }

    @EventListener
    public void onMqttConnectionFailed(
            MqttConnectionFailedEvent event) {

        logger.error(
                "Échec de connexion ou d'abonnement MQTT.",
                event.getCause());
    }
}
