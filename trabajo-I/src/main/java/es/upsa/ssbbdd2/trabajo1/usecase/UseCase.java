package es.upsa.ssbbdd2.trabajo1.usecase;

import es.upsa.ssbbdd2.trabajo1.entities.City;
import es.upsa.ssbbdd2.trabajo1.entities.CityWeather;
import es.upsa.ssbbdd2.trabajo1.entities.Weather;
import es.upsa.ssbbdd2.trabajo1.json.JsonParser;
import es.upsa.ssbbdd2.trabajo1.ndjson.NdjsonIO;
import es.upsa.ssbbdd2.trabajo1.openweather.OpenWeatherApi;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class UseCase {

    private final String apiKey;

    public UseCase(String apiKey) {
        this.apiKey = apiKey;
    }

    public void execute(File inputFile,
                        Predicate<City> predicate,
                        File newFile,
                        NdjsonIO ndjsonIO,
                        JsonParser jsonParser) throws Exception {


        List<City> cities = ndjsonIO.read(inputFile, predicate);


        OpenWeatherApi api = OpenWeatherApi.of(apiKey);

        List<CityWeather> results = new ArrayList<>();
        for (City city : cities) {
            String jsonWeather = api.requestCurrentWeather(
                    city.getLocation().getLatitude(),
                    city.getLocation().getLongitude()
            );
            Weather weather = jsonParser.readWeather(jsonWeather);
            results.add(new CityWeather(city, weather));
        }

        ndjsonIO.write(results, newFile);
    }
}
