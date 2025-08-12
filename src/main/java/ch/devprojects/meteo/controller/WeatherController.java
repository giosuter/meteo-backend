package ch.devprojects.meteo.controller;

import ch.devprojects.meteo.dto.CurrentWeatherDto;
import ch.devprojects.meteo.dto.ForecastDto;
import ch.devprojects.meteo.service.WeatherService;
import org.springframework.web.bind.annotation.*;

/**
 * HTTP boundary: reads query parameters, delegates to WeatherService, returns
 * typed DTOs. Allows optional country filter (ISO‑2).
 */
@RestController
@RequestMapping("/api/weather")
@CrossOrigin(origins = { "http://localhost:4200", "https://devprojects.ch" })
public class WeatherController {

	private final WeatherService service;

	public WeatherController(WeatherService service) {
		this.service = service;
	}

	/** GET /api/weather/current?city=Roma&country=IT */
	@GetMapping("/current")
	public CurrentWeatherDto current(@RequestParam String city, @RequestParam(required = false) String country) {
		return service.current(city, country);
	}

	/** GET /api/weather/forecast?city=Roma&country=IT */
	@GetMapping("/forecast")
	public ForecastDto forecast(@RequestParam String city, @RequestParam(required = false) String country) {
		return service.forecast5d(city, country);
	}
}