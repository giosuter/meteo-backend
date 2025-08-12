package ch.devprojects.meteo.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * Strongly-typed configuration for OpenWeather. Using @ConfigurationProperties gives: 
 * - IDE auto-complete for keys, 
 * - validation opportunities (if added later), 
 * - and no "unknown property" warnings.
 */
@Component
@ConfigurationProperties(prefix = "openweather")
public class WeatherProperties {

	/** API key; injected from env via application.properties. */
	private String apiKey;

	/**
	 * Base URL for OpenWeather endpoints (e.g. https://api.openweathermap.org/data/2.5).
	 */
	private String baseUrl;

	/** Units for temperatures/wind: metric, imperial, or standard. */
	private String units = "metric";

	public String getApiKey() {
		return apiKey;
	}

	public void setApiKey(String apiKey) {
		this.apiKey = apiKey;
	}

	public String getBaseUrl() {
		return baseUrl;
	}

	public void setBaseUrl(String baseUrl) {
		this.baseUrl = baseUrl;
	}

	public String getUnits() {
		return units;
	}

	public void setUnits(String units) {
		this.units = units;
	}
}