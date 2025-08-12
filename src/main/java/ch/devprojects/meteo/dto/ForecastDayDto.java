package ch.devprojects.meteo.dto;

/**
 * One aggregated forecast day from OpenWeatherMap's 5-day/3-hour feed.
 * Expose only what the UI needs: min/max temp, a representative
 * description/icon, and precipitation probability (POP).
 */
public class ForecastDayDto {

	private String date; // YYYY-MM-DD in the city's local time
	private double min; // daily minimum temperature
	private double max; // daily maximum temperature
	private String description;
	private String icon; // e.g., "10d" → https://openweathermap.org/img/wn/10d@2x.png
	private int pop; // precipitation probability in %

	public ForecastDayDto() {
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public double getMin() {
		return min;
	}

	public void setMin(double min) {
		this.min = min;
	}

	public double getMax() {
		return max;
	}

	public void setMax(double max) {
		this.max = max;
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

	public int getPop() {
		return pop;
	}

	public void setPop(int pop) {
		this.pop = pop;
	}
}