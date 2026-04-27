package es.upsa.ssbbdd2.trabajo1.json;

import es.upsa.ssbbdd2.trabajo1.entities.City;
import es.upsa.ssbbdd2.trabajo1.entities.CityWeather;
import es.upsa.ssbbdd2.trabajo1.entities.Weather;

public interface JsonParser {

    City readCity(String jsonCity);

    Weather readWeather(String jsonWeather);

    String write(CityWeather cityWeather);
}
