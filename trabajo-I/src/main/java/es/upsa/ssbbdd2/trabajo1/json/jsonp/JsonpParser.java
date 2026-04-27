package es.upsa.ssbbdd2.trabajo1.json.jsonp;

import es.upsa.ssbbdd2.trabajo1.entities.*;
import es.upsa.ssbbdd2.trabajo1.json.JsonParser;
import jakarta.json.*;

import java.io.StringReader;
import java.time.*;
import java.util.HashMap;
import java.util.Map;

public class JsonpParser implements JsonParser {

    private static final ZoneId ZONE_ID = ZoneId.of("Europe/Madrid");

    private JsonObject readObject(String json) {
        try (JsonReader reader = Json.createReader(new StringReader(json))) {
            return reader.readObject();
        }
    }

    @Override
    public City readCity(String jsonCity) {
        JsonObject root = readObject(jsonCity);

        String name = root.getString("name", null);
        String displayName = root.getString("display_name", null);
        long population = root.containsKey("population") ?
                root.getJsonNumber("population").longValue() : 0L;

        JsonObject addr = root.getJsonObject("address");
        Address address = Address.builder()
                .withCity(addr.getString("city", null))
                .withProvince(addr.getString("province", null))
                .withState(addr.getString("state", null))
                .withCountry(addr.getString("country", null))
                .withCountryCode(addr.getString("country_code", null))
                .withArchipelago(addr.getString("archipelago", null))
                .build();

        JsonArray loc = root.getJsonArray("location");
        Location location = Location.builder()
                .withLongitude(loc.getJsonNumber(0).doubleValue())
                .withLatitude(loc.getJsonNumber(1).doubleValue())
                .build();

        Map<String, String> otherNames = new HashMap<>();
        if (root.containsKey("other_names")) {
            JsonObject other = root.getJsonObject("other_names");
            for (String key : other.keySet()) {
                if (key.startsWith("name:")) {
                    String lang = key.substring(5);
                    otherNames.put(lang, other.getString(key, null));
                }
            }
        }

        return City.builder()
                .withName(name)
                .withDisplayName(displayName)
                .withPopulation(population)
                .withAddress(address)
                .withLocation(location)
                .withOtherNames(otherNames)
                .build();
    }

    @Override
    public Weather readWeather(String jsonWeather) {
        JsonObject root = readObject(jsonWeather);
        JsonObject main = root.getJsonObject("main");
        JsonObject wind = root.getJsonObject("wind");
        JsonObject clouds = root.getJsonObject("clouds");
        JsonObject sys = root.getJsonObject("sys");

        String description = null;
        if (root.containsKey("weather")) {
            JsonArray w = root.getJsonArray("weather");
            if (!w.isEmpty()) {
                JsonObject obj = w.getJsonObject(0);
                description = obj.getString("description", null);
            }
        }

        return Weather.builder()
                .withDescription(description)
                .withTemp(main.getJsonNumber("temp").doubleValue())
                .withFeelsLike(main.getJsonNumber("feels_like").doubleValue())
                .withHumidity(main.getJsonNumber("humidity").doubleValue())
                .withWindSpeed(wind.getJsonNumber("speed").doubleValue())
                .withClouds(clouds.getJsonNumber("all").doubleValue())
                .withDateTime(toLocal(root.getJsonNumber("dt").longValue()))
                .withSunrise(toLocal(sys.getJsonNumber("sunrise").longValue()))
                .withSunset(toLocal(sys.getJsonNumber("sunset").longValue()))
                .build();
    }

    @Override
    public String write(CityWeather cw) {
        JsonObjectBuilder other = Json.createObjectBuilder();
        cw.getCity().getOtherNames().forEach(other::add);

        JsonObject json = Json.createObjectBuilder()
                .add("city", Json.createObjectBuilder()
                        .add("name", cw.getCity().getName())
                        .add("display_name", cw.getCity().getDisplayName())
                        .add("population", cw.getCity().getPopulation())
                        .add("address", Json.createObjectBuilder()
                                .add("city", orNull(cw.getCity().getAddress().getCity()))
                                .add("province", orNull(cw.getCity().getAddress().getProvince()))
                                .add("state", orNull(cw.getCity().getAddress().getState()))
                                .add("country", orNull(cw.getCity().getAddress().getCountry()))
                                .add("country_code", orNull(cw.getCity().getAddress().getCountryCode()))
                                .add("archipelago", orNull(cw.getCity().getAddress().getArchipelago()))
                        )
                        .add("location", Json.createArrayBuilder()
                                .add(cw.getCity().getLocation().getLongitude())
                                .add(cw.getCity().getLocation().getLatitude()))
                        .add("other_names", other)
                )
                .add("weather", Json.createObjectBuilder()
                        .add("description", cw.getWeather().getDescription())
                        .add("temp", cw.getWeather().getTemp())
                        .add("feels_like", cw.getWeather().getFeelsLike())
                        .add("humidity", cw.getWeather().getHumidity())
                        .add("wind_speed", cw.getWeather().getWindSpeed())
                        .add("clouds", cw.getWeather().getClouds())
                        .add("dt", cw.getWeather().getDateTime().toString())
                        .add("sunrise", cw.getWeather().getSunrise().toString())
                        .add("sunset", cw.getWeather().getSunset().toString())
                )
                .build();

        return json.toString();
    }

    private JsonValue orNull(String s) {
        return s == null ? JsonValue.NULL : Json.createValue(s);
    }

    private LocalDateTime toLocal(long epoch) {
        return Instant.ofEpochSecond(epoch).atZone(ZONE_ID).toLocalDateTime();
    }
}
