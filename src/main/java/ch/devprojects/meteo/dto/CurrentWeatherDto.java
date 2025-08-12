package ch.devprojects.meteo.dto;

/**
 * DTO representing a compact "current weather" snapshot for the UI. 
 */
public class CurrentWeatherDto {

	private String city;
	private String country;
	private double temp;
	private double feelsLike;
	private int humidity;
	private double windKph;
	private String description;
	private String icon; // e.g., "01d" → https://openweathermap.org/img/wn/01d@2x.png
	private long sunrise; // epoch seconds
	private long sunset; // epoch seconds

	public CurrentWeatherDto() {
		// Intentionally empty (Jackson needs a no-arg constructor)
	}

	// --- Getters & Setters ---

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public double getTemp() {
		return temp;
	}

	public void setTemp(double temp) {
		this.temp = temp;
	}

	public double getFeelsLike() {
		return feelsLike;
	}

	public void setFeelsLike(double feelsLike) {
		this.feelsLike = feelsLike;
	}

	public int getHumidity() {
		return humidity;
	}

	public void setHumidity(int humidity) {
		this.humidity = humidity;
	}

	public double getWindKph() {
		return windKph;
	}

	public void setWindKph(double windKph) {
		this.windKph = windKph;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getIcon() {
		return icon;
	}

	public void setIcon(String icon) {
		this.icon = icon;
	}

	public long getSunrise() {
		return sunrise;
	}

	public void setSunrise(long sunrise) {
		this.sunrise = sunrise;
	}

	public long getSunset() {
		return sunset;
	}

	public void setSunset(long sunset) {
		this.sunset = sunset;
	}
}