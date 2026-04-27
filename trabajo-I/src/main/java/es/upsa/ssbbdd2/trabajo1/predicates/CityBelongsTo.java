package es.upsa.ssbbdd2.trabajo1.predicates;

import es.upsa.ssbbdd2.trabajo1.entities.City;

import java.util.function.Predicate;

public class CityBelongsTo implements Predicate<City> {

    private final String state;

    public CityBelongsTo(String state) {
        this.state = state;
    }

    @Override
    public boolean test(City city) {
        if (city == null || city.getAddress() == null) return false;

        String st = city.getAddress().getState();
        if (st == null || st.isBlank()) {
            st = city.getAddress().getArchipelago();
        }

        if (st == null) return false;

        return st.equalsIgnoreCase(state);
    }
}
