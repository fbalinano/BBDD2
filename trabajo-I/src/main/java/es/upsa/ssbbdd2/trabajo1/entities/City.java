package es.upsa.ssbbdd2.trabajo1.entities;

import jakarta.json.bind.annotation.JsonbProperty;
import lombok.*;

import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder(setterPrefix = "with")
public class City {

    private String name;

    @JsonbProperty("display_name")
    private String displayName;

    private Address address;
    private long population;

    @JsonbProperty("other_names")
    private Map<String, String> otherNames;

    private Location location;
}
