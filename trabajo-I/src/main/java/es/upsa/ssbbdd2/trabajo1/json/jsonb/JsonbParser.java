package es.upsa.ssbbdd2.trabajo1.json.jsonb;

import es.upsa.ssbbdd2.trabajo1.entities.*;
import es.upsa.ssbbdd2.trabajo1.json.JsonParser;
import jakarta.json.bind.Jsonb;
import jakarta.json.bind.JsonbBuilder;
import jakarta.json.bind.annotation.JsonbProperty;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class JsonbParser implements JsonParser {

    private static final ZoneId ZONE_ID = ZoneId.of("Europe/Madrid");

    private LocalDateTime toLocal(long epochSeconds) {
        return Instant.ofEpochSecond(epochSeconds).atZone(ZONE_ID).toLocalDateTime();
    }

    @Override
    public City readCity(String jsonCity) {
        try (Jsonb jsonb = JsonbBuilder.create()) {
            City raw = jsonb.fromJson(jsonCity, City.class);

            Map<String, String> normalized = new HashMap<>();
            if (raw.getOtherNames() != null) {
                for (Map.Entry<String, String> e : raw.getOtherNames().entrySet()) {
                    String key = e.getKey();
                    if (key != null && key.startsWith("name:")) {
                        String lang = key.substring("name:".length());
                        normalized.put(lang, e.getValue());
                    }
                }
            }

            return City.builder()
                    .withName(raw.getName())
                    .withDisplayName(raw.getDisplayName())
                    .withPopulation(raw.getPopulation())
                    .withAddress(raw.getAddress())
                    .withLocation(raw.getLocation())
                    .withOtherNames(normalized)
                    .build();

        } catch (Exception ex) {
            throw new RuntimeException("Error parsing City with JSON-B", ex);
        }
    }

    @Override
    public Weather readWeather(String jsonWeather) {
        try (Jsonb jsonb = JsonbBuilder.create()) {
            WeatherResponse dto = jsonb.fromJson(jsonWeather, WeatherResponse.class);

            String description = null;
            if (dto.weather != null && !dto.weather.isEmpty()) {
                description = dto.weather.get(0).description;
            }

            return Weather.builder()
                    .withDateTime(toLocal(dto.dt))
                    .withDescription(description)
                    .withTemp(dto.main != null ? dto.main.temp : 0d)
                    .withFeelsLike(dto.main != null ? dto.main.feelsLike : 0d)
                    .withHumidity(dto.main != null ? dto.main.humidity : 0d)
                    .withWindSpeed(dto.wind != null ? dto.wind.speed : 0d)
                    .withClouds(dto.clouds != null ? dto.clouds.all : 0d)
                    .withSunrise(dto.sys != null ? toLocal(dto.sys.sunrise) : null)
                    .withSunset(dto.sys != null ? toLocal(dto.sys.sunset) : null)
                    .build();

        } catch (Exception ex) {
            throw new RuntimeException("Error parsing Weather with JSON-B", ex);
        }
    }

    @Override
    public String write(CityWeather cityWeather) {
        try (Jsonb jsonb = JsonbBuilder.create()) {
            return jsonb.toJson(cityWeather);
        } catch (Exception ex) {
            throw new RuntimeException("Error writing CityWeather with JSON-B", ex);
        }
    }

    public static class WeatherResponse {
        public long dt;
        public Main main;
        public Wind wind;
        public Clouds clouds;
        public Sys sys;
        public List<WeatherItem> weather;
    }

    public static class Main {
        public double temp;

        @JsonbProperty("feels_like")
        public double feelsLike;

        public double humidity;
    }

    public static class Wind {
        public double speed;
    }

    public static class Clouds {
        public double all;
    }

    public static class Sys {
        public long sunrise;
        public long sunset;
    }

    public static class WeatherItem {
        public String description;
    }
}
