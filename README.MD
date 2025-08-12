# Meteo Project — API and Front-End URLs

This table shows the correct endpoints for **localhost** (development) and **production** (Hostpoint) environments,  
for both **current weather** and **5-day forecast**, with optional country codes to disambiguate cities.

| Environment | Service     | Endpoint Type   | Example URL                                                                 |
|-------------|-------------|-----------------|------------------------------------------------------------------------------|
| Localhost   | Back-End    | Current Weather | `http://localhost:8080/meteo-backend/api/weather/current?city=Zurich`        |
| Localhost   | Back-End    | Forecast (5d)   | `http://localhost:8080/meteo-backend/api/weather/forecast?city=Zurich`       |
| Localhost   | Back-End    | Current (with country) | `http://localhost:8080/meteo-backend/api/weather/current?city=Rome&country=IT` |
| Localhost   | Back-End    | Forecast (with country) | `http://localhost:8080/meteo-backend/api/weather/forecast?city=Rome&country=IT` |
| Localhost   | Front-End   | Angular App     | `http://localhost:4200`                                                     |

| Production  | Back-End    | Current Weather | `https://devprojects.ch/meteo-backend/api/weather/current?city=Zurich`       |
| Production  | Back-End    | Forecast (5d)   | `https://devprojects.ch/meteo-backend/api/weather/forecast?city=Zurich`      |
| Production  | Back-End    | Current (with country) | `https://devprojects.ch/meteo-backend/api/weather/current?city=Rome&country=IT` |
| Production  | Back-End    | Forecast (with country) | `https://devprojects.ch/meteo-backend/api/weather/forecast?city=Rome&country=IT` |
| Production  | Front-End   | Angular App     | `https://devprojects.ch/meteo`                                              |

---

## Notes

- `country` is **optional** — use it only for cities with duplicates (e.g., `Rome`, `Paris`, `London`).
- Forecast returns up to **5 days** with daily min/max temperatures, description, icon, and precipitation probability.
- All endpoints return JSON ready for UI integration.