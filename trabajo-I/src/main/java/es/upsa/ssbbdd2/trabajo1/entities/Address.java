package es.upsa.ssbbdd2.trabajo1.entities;

import jakarta.json.bind.annotation.JsonbProperty;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder(setterPrefix = "with")
public class Address {

    private String city;
    private String province;
    private String state;
    private String country;
    @JsonbProperty("country_code")
    private String countryCode;
    private String archipelago;
}
