package es.upsa.ssbbdd2.trabajo1.predicates;

import es.upsa.ssbbdd2.trabajo1.entities.City;

import java.util.Map;
import java.util.function.Predicate;

public class CityHasOtherNamePredicate implements Predicate<City> {

    private final String languageCode;
    private final String name;

    public CityHasOtherNamePredicate(String languageCode, String name) {
        this.languageCode = languageCode;
        this.name = name;
    }

    @Override
    public boolean test(City city) {
        if (city == null) return false;

        Map<String, String> other = city.getOtherNames();
        if (other == null) return false;

        String value = other.get(languageCode);
        if (value == null) return false;

        return value.equalsIgnoreCase(name);
    }
}
