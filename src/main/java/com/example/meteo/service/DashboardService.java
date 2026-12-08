package com.example.meteo.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class DashboardService {

    private static final Logger logger =
            LoggerFactory.getLogger(DashboardService.class);

    private WelcomeService welcomeService;

    // Constructeur
    public DashboardService() {
        logger.info("DashboardService créé !");
    }

    // Injection par setter
    @Autowired
    public void setWelcomeService(WelcomeService welcomeService) {

        this.welcomeService = welcomeService;

        logger.info("Injection par setter réussie !");
    }

    // Génération du message de présentation
    public String displayStatus() {

        if (welcomeService == null) {
            throw new IllegalStateException(
                    "WelcomeService n'a pas été injecté."
            );
        }

        return welcomeService.getWelcomeMessage();
    }
}