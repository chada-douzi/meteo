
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

    public MqttMessageReceiver(
            MesureService mesureService,
            ObjectMapper objectMapper) {

        this.mesureService = mesureService;
        this.objectMapper = objectMapper;
    }

    @ServiceActivator(inputChannel = "mqttInputChannel")
    public void recevoirMessage(
            String payload,
            @Header(MqttHeaders.RECEIVED_TOPIC) String topic) {

        logger.info("Message MQTT recu !");
        logger.info("Topic : {}", topic);
        logger.info("Payload : {}", payload);

        try {

            // Extraire l'identifiant du capteur depuis le topic MQTT
            String capteurId = topic.substring(
                    topic.lastIndexOf('/') + 1
            );

            // Vérifier le format de l'identifiant du capteur
            if (!capteurId.matches("C\\d{2,}")) {
                logger.warn(
                        "Identifiant de capteur invalide : {}",
                        capteurId
                );
                return;
            }

            // Convertir le JSON en objet JsonNode
            JsonNode json = objectMapper.readTree(payload);

            // Récupérer les valeurs de température et d'humidité
            JsonNode temperatureNode = json.get("temperature");
         // Accepter "humidity" et "humidite"
            JsonNode humiditeNode = json.has("humidity")
                    ? json.get("humidity")
                    : json.get("humidite");

            // Vérifier la présence et le type numérique des données
            if (temperatureNode == null || !temperatureNode.isNumber()
                    || humiditeNode == null || !humiditeNode.isNumber()) {

                logger.warn(
                        "Donnees invalides : temperature ou humidite manquante ou non numerique."
                );
                return;
            }

            double temperature = temperatureNode.asDouble();
            double humidite = humiditeNode.asDouble();

            // Enregistrer la mesure avec son véritable objet Capteur
            Mesure mesureEnregistree = mesureService.enregistrerMesure(
                    capteurId,
                    temperature,
                    humidite,
                    LocalDateTime.now()
            );

            logger.info("Mesure enregistree avec succes !");
            logger.info("ID mesure : {}", mesureEnregistree.getId());
            logger.info("Capteur : {}", mesureEnregistree.getCapteurId());
            logger.info("Temperature : {}", mesureEnregistree.getTemperature());
            logger.info("Humidite : {}", mesureEnregistree.getHumidite());

        } catch (JsonProcessingException e) {

            logger.error(
                    "Erreur lors de la lecture du JSON MQTT : {}",
                    e.getMessage()
            );
        }
    }
}
