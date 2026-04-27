package es.upsa.ssbbdd2.trabajo1.entities;

import es.upsa.ssbbdd2.trabajo1.json.jsonb.LocationAdapter;
import jakarta.json.bind.annotation.JsonbTypeAdapter;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder(setterPrefix = "with")
@JsonbTypeAdapter(LocationAdapter.class)
public class Location {
    private double longitude;
    private double latitude;
}
