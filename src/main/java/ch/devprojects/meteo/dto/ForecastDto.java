package ch.devprojects.meteo.dto;

import java.util.List;

/**
 * Container for a 5-day forecast summary for a given city/country.
 */
public class ForecastDto {

	private String city;
	private String country;
	private List<ForecastDayDto> days;

	public ForecastDto() {
	}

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

	public List<ForecastDayDto> getDays() {
		return days;
	}

	public void setDays(List<ForecastDayDto> days) {
		this.days = days;
	}
}