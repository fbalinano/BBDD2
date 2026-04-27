package es.upsa.ssbbdd2.trabajo2.domain.entities;


import lombok.*;

@Data
@Builder(setterPrefix="with")
@NoArgsConstructor
@AllArgsConstructor
public class CantidadIngrediente {
    private String nombre;
    private int cantidad;
}

