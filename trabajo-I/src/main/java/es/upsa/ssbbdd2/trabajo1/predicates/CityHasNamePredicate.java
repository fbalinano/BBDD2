package es.upsa.ssbbdd2.trabajo1.predicates;

import es.upsa.ssbbdd2.trabajo1.entities.City;

import java.util.function.Predicate;

public class CityHasNamePredicate implements Predicate<City> {

    private final String name;

    public CityHasNamePredicate(String name) {
        this.name = name;
    }

    @Override
    public boolean test(City city) {
        if (city == null || city.getName() == null) return false;
        return city.getName().equalsIgnoreCase(name);
    }
}
