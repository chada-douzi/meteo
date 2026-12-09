
package com.example.meteo.controller;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.meteo.service.DashboardService;
import com.example.meteo.service.StationInfo;

@Controller
public class HomeController {

    private final DashboardService dashboardService;
    private final StationInfo stationInfo;

    // Injection des dépendances par constructeur
    public HomeController(DashboardService dashboardService,
                          StationInfo stationInfo) {
        this.dashboardService = dashboardService;
        this.stationInfo = stationInfo;
    }

    // Page d'accueil
    @GetMapping("/")
    public String home(Model model) {

        model.addAttribute("stationName",
                stationInfo.getStationName());

        model.addAttribute("version",
                stationInfo.getVersion());

        model.addAttribute("welcomeMessage",
                dashboardService.displayStatus());

        model.addAttribute("currentDate",
                LocalDateTime.now().format(
                        DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")
                )
        );

        return "index";
    }
}
