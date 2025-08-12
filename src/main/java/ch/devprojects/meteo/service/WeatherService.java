package ch.devprojects.meteo.service;

import ch.devprojects.meteo.dto.CurrentWeatherDto;
import ch.devprojects.meteo.dto.ForecastDto;

/**
 * Weather use cases exposed to the HTTP layer.
 */
public interface WeatherService {

	/**
	 * Current weather for a city, optionally filtered by country code (ISO‑2).
	 * Examples: ("Zurich", null), ("Rome", "IT"), ("Rome", "US")
	 */
	CurrentWeatherDto current(String city, String country);

	/**
	 * 5‑day forecast for a city, optionally filtered by country code (ISO‑2).
	 */
	ForecastDto forecast5d(String city, String country);
}