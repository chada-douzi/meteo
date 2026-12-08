package com.example.meteo.service;

import org.springframework.stereotype.Component;

@Component
public class StationInfo {
	  private final String stationName = "Station Météo Centrale";
	    private final String version = "1.0.0";

	    public String getStationName() {
	        return stationName;
	    }

	    public String getVersion() {
	        return version;
	    }

}
