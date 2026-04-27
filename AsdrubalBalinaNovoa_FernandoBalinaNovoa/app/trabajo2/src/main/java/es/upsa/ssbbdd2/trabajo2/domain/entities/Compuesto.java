package es.upsa.ssbbdd2.trabajo2.domain.entities;

import lombok.*;

@Data
@Builder(setterPrefix = "with")
@NoArgsConstructor
@AllArgsConstructor
public class Compuesto {
    private Ingrediente ingrediente;
    private int cantidad;
}

