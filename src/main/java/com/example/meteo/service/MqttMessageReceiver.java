
package com.example.meteo.service;

import java.time.LocalDateTime;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.integration.annotation.ServiceActivator;
import org.springframework.integration.mqtt.support.MqttHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Component;

import com.example.meteo.model.Mesure;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

@Component
public class MqttMessageReceiver {

    private static final Logger logger =
            LoggerFactory.getLogger(MqttMessageReceiver.class);

    private final MesureService mesureService;
    private final ObjectMapper objectMapper;

    // Injection par constructeur
    public MqttMessageReceiver(
            MesureService mesureService,
            ObjectMapper objectMapper) {

        this.mesureService = mesureService;
        this.objectMapper = objectMapper;
    }

    @ServiceActivator(inputChannel = "mqttInputChannel")
    public void receiveMessage(
            String payload,
            @Header(MqttHeaders.RECEIVED_TOPIC) String topic) {

        logger.info("========== MESSAGE MQTT RECU ==========");
        logger.info("Topic : {}", topic);
        logger.info("Donnees : {}", payload);

        try {
            // Extraire l'identifiant du capteur depuis le topic
            String capteurId = topic.substring(topic.lastIndexOf('/') + 1);

            if (!capteurId.matches("C\\d{2,}")) {
                logger.warn("Identifiant de capteur invalide : {}", capteurId);
                return;
            }

            // Lire le contenu JSON
            JsonNode json = objectMapper.readTree(payload);

            JsonNode temperatureNode = json.get("temperature");
            // Accepter "humidity" (énoncé) et "humidite" (format actuel)
            JsonNode humiditeNode = json.has("humidity")
                    ? json.get("humidity")
                    : json.get("humidite");
            // Vérifier les données reçues
            if (temperatureNode == null || !temperatureNode.isNumber()
                    || humiditeNode == null || !humiditeNode.isNumber()) {

                logger.warn("Message MQTT invalide : temperature ou humidite absente/invalide.");
                return;
            }

            Double temperature = temperatureNode.asDouble();
            Double humidite = humiditeNode.asDouble();

            // Créer la mesure
            Mesure mesure = new Mesure(
                    capteurId,
                    temperature,
                    humidite,
                    LocalDateTime.now()
            );

            // Enregistrer dans MySQL
            Mesure mesureEnregistree =
                    mesureService.enregistrerMesure(mesure);

            logger.info("Mesure enregistree avec succes !");
            logger.info("ID mesure : {}", mesureEnregistree.getId());
            logger.info("Capteur : {}", mesureEnregistree.getCapteurId());
            logger.info("Temperature : {}", mesureEnregistree.getTemperature());
            logger.info("Humidite : {}", mesureEnregistree.getHumidite());

        } catch (JsonProcessingException e) {
            logger.error("Erreur : le message MQTT ne contient pas un JSON valide.", e);
        }

        logger.info("========================================");
    }
}
