package es.upsa.ssbbdd2.trabajo1.entities;

import jakarta.json.bind.annotation.JsonbProperty;
import lombok.*;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder(setterPrefix = "with")
public class Weather {

    @JsonbProperty("dt")
    private LocalDateTime dateTime;

    private String description;

    private double temp;

    @JsonbProperty("feels_like")
    private double feelsLike;

    private double humidity;

    @JsonbProperty("wind_speed")
    private double windSpeed;

    private double clouds;

    private LocalDateTime sunrise;
    private LocalDateTime sunset;
}
