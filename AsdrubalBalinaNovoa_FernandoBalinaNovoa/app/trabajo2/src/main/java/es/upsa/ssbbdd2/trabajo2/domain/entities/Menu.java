package es.upsa.ssbbdd2.trabajo2.domain.entities;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Data
@Builder(setterPrefix = "with")
@NoArgsConstructor
@AllArgsConstructor
public class Menu
{
    private int id;
    private String nombre;
    private double precio;
    private LocalDate desde;
    private LocalDate hasta;
    private List<String> platos;
    private Map<Tipo, List<Plato>> platosPorTipo;
}