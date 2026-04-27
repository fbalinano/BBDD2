package es.upsa.ssbbdd2.trabajo1.json.jsonb;

import es.upsa.ssbbdd2.trabajo1.entities.Location;
import jakarta.json.bind.adapter.JsonbAdapter;

public class LocationAdapter implements JsonbAdapter<Location, double[]> {

    @Override
    public double[] adaptToJson(Location location) throws Exception {
        if (location == null) {
            return null;
        }
        return new double[] {
                location.getLongitude(),
                location.getLatitude()
        };
    }

    @Override
    public Location adaptFromJson(double[] value) throws Exception {
        if (value == null || value.length < 2) {
            return null;
        }
        return Location.builder()
                .withLongitude(value[0])
                .withLatitude(value[1])
                .build();
    }
}
