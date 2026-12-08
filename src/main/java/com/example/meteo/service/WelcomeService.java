
package com.example.meteo.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class WelcomeService {

    private static final Logger logger =
            LoggerFactory.getLogger(WelcomeService.class);

    private final StationInfo stationInfo;

    // Injection par constructeur
    @Autowired
    public WelcomeService(StationInfo stationInfo) {
        this.stationInfo = stationInfo;

        logger.info("Injection par constructeur réussie !");
    }

    // Génération du message de bienvenue
    public String getWelcomeMessage() {
        return "Bienvenue sur " + stationInfo.getStationName();
    }
}
