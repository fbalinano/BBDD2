package es.upsa.ssbbdd2.trabajo1.ndjson;

import es.upsa.ssbbdd2.trabajo1.entities.City;
import es.upsa.ssbbdd2.trabajo1.entities.CityWeather;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.function.Predicate;

public interface NdjsonIO {

    List<City> read(File file, Predicate<City> predicate) throws IOException;

    void write(List<CityWeather> list, File file) throws IOException;
}
