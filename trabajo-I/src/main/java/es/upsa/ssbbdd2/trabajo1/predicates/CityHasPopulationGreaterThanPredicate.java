package es.upsa.ssbbdd2.trabajo1.predicates;

import es.upsa.ssbbdd2.trabajo1.entities.City;

import java.util.function.Predicate;

public class CityHasPopulationGreaterThanPredicate implements Predicate<City> {

    private final long min;

    public CityHasPopulationGreaterThanPredicate(long min) {
        this.min = min;
    }

    @Override
    public boolean test(City city) {
        if (city == null) return false;
        return city.getPopulation() > min;
    }
}
