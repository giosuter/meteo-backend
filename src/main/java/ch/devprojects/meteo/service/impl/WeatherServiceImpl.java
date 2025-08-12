package ch.devprojects.meteo.service.impl;

import ch.devprojects.meteo.config.WeatherProperties;
import ch.devprojects.meteo.dto.CurrentWeatherDto;
import ch.devprojects.meteo.dto.ForecastDayDto;
import ch.devprojects.meteo.dto.ForecastDto;
import ch.devprojects.meteo.service.WeatherService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Calls OpenWeatherMap and maps responses to compact DTOs. Uses
 * UriComponentsBuilder.fromUri(base) to avoid deprecated methods.
 */
@Service
public class WeatherServiceImpl implements WeatherService {

	private final WeatherProperties props;
	private final RestClient http = RestClient.create();

	public WeatherServiceImpl(WeatherProperties props) {
		this.props = props;
	}

	@Override
	public CurrentWeatherDto current(String city, String country) {
		ensureConfigured();

		String q = cityQuery(city, country);
		URI base = URI.create(props.getBaseUrl()); // e.g. https://api.openweathermap.org/data/2.5

		String url = UriComponentsBuilder.fromUri(base).path("/weather").queryParam("q", q)
				.queryParam("appid", props.getApiKey()).queryParam("units", props.getUnits()).build().toUriString();

		ResponseEntity<Map> res = http.get().uri(url).retrieve().toEntity(Map.class);

		return mapCurrent(toMap(res.getBody()));
	}

	@Override
	public ForecastDto forecast5d(String city, String country) {
		ensureConfigured();

		String q = cityQuery(city, country);
		URI base = URI.create(props.getBaseUrl());

		String url = UriComponentsBuilder.fromUri(base).path("/forecast").queryParam("q", q)
				.queryParam("appid", props.getApiKey()).queryParam("units", props.getUnits()).build().toUriString();

		ResponseEntity<Map> res = http.get().uri(url).retrieve().toEntity(Map.class);

		return mapForecast(toMap(res.getBody()));
	}

	// ---------------------------------------------------------------------
	// Mapping
	// ---------------------------------------------------------------------

	private CurrentWeatherDto mapCurrent(Map<String, Object> body) {
		Map<String, Object> sys = mapOf(body.get("sys"));
		Map<String, Object> main = mapOf(body.get("main"));
		Map<String, Object> wind = mapOf(body.get("wind"));
		List<Map<String, Object>> w = listOfMap(body.get("weather"));
		Map<String, Object> w0 = w.isEmpty() ? Map.of() : w.get(0);

		CurrentWeatherDto dto = new CurrentWeatherDto();
		dto.setCity(asStr(body.get("name")));
		dto.setCountry(asStr(sys.get("country")));
		dto.setTemp(asDbl(main.get("temp")));
		dto.setFeelsLike(asDbl(main.get("feels_like")));
		dto.setHumidity((int) Math.round(asDbl(main.get("humidity"))));
		dto.setWindKph(asDbl(wind.get("speed")) * 3.6); // m/s → km/h
		dto.setDescription(asStr(w0.get("description")));
		dto.setIcon(asStr(w0.get("icon")));
		dto.setSunrise(asLong(sys.get("sunrise")));
		dto.setSunset(asLong(sys.get("sunset")));
		return dto;
	}

	private ForecastDto mapForecast(Map<String, Object> body) {
		Map<String, Object> city = mapOf(body.get("city"));
		List<Map<String, Object>> list = listOfMap(body.get("list"));

		int tzOffsetSec = asInt(city.get("timezone"), 0);
		ZoneOffset zone = ZoneOffset.ofTotalSeconds(tzOffsetSec);

		// Group 3‑hour slices by local date (YYYY‑MM‑DD)
		Map<String, List<Map<String, Object>>> byDate = list.stream().collect(Collectors.groupingBy(entry -> {
			long epoch = asLong(entry.get("dt"));
			return Instant.ofEpochSecond(epoch).atOffset(zone).toLocalDate().toString();
		}, LinkedHashMap::new, Collectors.toList()));

		List<ForecastDayDto> days = new ArrayList<>();

		for (Map.Entry<String, List<Map<String, Object>>> e : byDate.entrySet()) {
			String date = e.getKey();
			List<Map<String, Object>> slices = e.getValue();

			double min = Double.POSITIVE_INFINITY;
			double max = Double.NEGATIVE_INFINITY;

			for (Map<String, Object> s : slices) {
				Map<String, Object> m = mapOf(s.get("main"));
				min = Math.min(min, asDbl(m.get("temp_min")));
				max = Math.max(max, asDbl(m.get("temp_max")));
			}

			// Representative slice around midday for icon/description
			Map<String, Object> rep = slices.stream()
					.min(Comparator.comparing(m -> Math.abs((asLong(m.get("dt")) % 86400) - 12 * 3600L)))
					.orElse(slices.get(0));

			List<Map<String, Object>> repWeather = listOfMap(rep.get("weather"));
			Map<String, Object> w0 = repWeather.isEmpty() ? Map.of() : repWeather.get(0);

			ForecastDayDto day = new ForecastDayDto();
			day.setDate(date);
			day.setMin(round1(min));
			day.setMax(round1(max));
			day.setDescription(asStr(w0.get("description")));
			day.setIcon(asStr(w0.get("icon")));
			day.setPop((int) Math.round(100 * asDbl(rep.getOrDefault("pop", 0.0))));
			days.add(day);
		}

		if (days.size() > 5) {
			days = days.subList(0, 5);
		}

		ForecastDto dto = new ForecastDto();
		dto.setCity(asStr(city.get("name")));
		dto.setCountry(asStr(city.get("country")));
		dto.setDays(days);
		return dto;
	}

	// ---------------------------------------------------------------------
	// Helpers
	// ---------------------------------------------------------------------

	private static String cityQuery(String city, String country) {
		if (country == null || country.isBlank())
			return city;
		return city + "," + country.trim();
	}

	@SuppressWarnings("unchecked")
	private static Map<String, Object> mapOf(Object o) {
		return (o instanceof Map) ? (Map<String, Object>) o : Map.of();
	}

	@SuppressWarnings("unchecked")
	private static List<Map<String, Object>> listOfMap(Object o) {
		return (o instanceof List) ? (List<Map<String, Object>>) o : List.of();
	}

	private static Map<String, Object> toMap(Object o) {
		return mapOf(o);
	}

	private static String asStr(Object o) {
		return (o == null) ? "" : String.valueOf(o);
	}

	private static double asDbl(Object o) {
		if (o instanceof Number n)
			return n.doubleValue();
		try {
			return Double.parseDouble(String.valueOf(o));
		} catch (Exception e) {
			return 0.0;
		}
	}

	private static long asLong(Object o) {
		if (o instanceof Number n)
			return n.longValue();
		try {
			return Long.parseLong(String.valueOf(o));
		} catch (Exception e) {
			return 0L;
		}
	}

	private static int asInt(Object o, int def) {
		if (o instanceof Number n)
			return n.intValue();
		try {
			return Integer.parseInt(String.valueOf(o));
		} catch (Exception e) {
			return def;
		}
	}

	private static double round1(double v) {
		return Math.round(v * 10.0) / 10.0;
	}

	private void ensureConfigured() {
		if (props.getApiKey() == null || props.getApiKey().isBlank()) {
			throw new IllegalStateException("OpenWeather API key is missing. Define OPENWEATHER_API_KEY.");
		}
		if (props.getBaseUrl() == null || props.getBaseUrl().isBlank()) {
			throw new IllegalStateException("OpenWeather baseUrl is missing.");
		}
	}
}