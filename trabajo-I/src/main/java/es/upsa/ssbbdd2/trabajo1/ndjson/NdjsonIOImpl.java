package es.upsa.ssbbdd2.trabajo1.ndjson;

import es.upsa.ssbbdd2.trabajo1.entities.City;
import es.upsa.ssbbdd2.trabajo1.entities.CityWeather;
import es.upsa.ssbbdd2.trabajo1.json.JsonParser;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class NdjsonIOImpl implements NdjsonIO {

    private final JsonParser parser;

    public NdjsonIOImpl(JsonParser parser) {
        this.parser = parser;
    }

    @Override
    public List<City> read(File file, Predicate<City> predicate) throws IOException {
        List<City> cities = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8))) {

            String line;
            while ((line = reader.readLine()) != null) {
                City city = parser.readCity(line);
                if (predicate.test(city)) {
                    cities.add(city);
                }
            }
        }
        return cities;
    }

    @Override
    public void write(List<CityWeather> citiesWithWeather, File file) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(file), StandardCharsets.UTF_8))) {

            for (CityWeather cw : citiesWithWeather) {
                String jsonLine = parser.write(cw);
                writer.write(jsonLine);
                writer.newLine();
            }
        }
    }
}
