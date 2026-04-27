package es.upsa.ssbbdd2.trabajo1.entities;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder(setterPrefix = "with")
public class CityWeather {
    private City city;
    private Weather weather;
}
