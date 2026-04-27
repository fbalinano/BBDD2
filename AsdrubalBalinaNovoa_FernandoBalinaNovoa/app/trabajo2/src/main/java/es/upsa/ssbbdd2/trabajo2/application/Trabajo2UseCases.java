package es.upsa.ssbbdd2.trabajo2.application;

import es.upsa.ssbbdd2.trabajo2.domain.entities.*;
import es.upsa.ssbbdd2.trabajo2.domain.exceptions.TrabajoException;

import java.time.LocalDate;
import java.util.List;

public interface Trabajo2UseCases {

    Ingrediente registrarIngrediente(String nombre, UnidadMedia unidadMedia) throws TrabajoException;

    Plato registrarPlato(String nombre, String descripcion, double precio, Tipo tipo, List<CantidadIngrediente> cantidadesIngredientes) throws TrabajoException;

    Menu registrarMenu(String nombre, LocalDate desde, LocalDate hasta, List<String> platos) throws TrabajoException;

    List<Menu> buscarMenu(LocalDate fecha) throws TrabajoException;

    List<Plato> buscarPlatoConIntolerancias(Tipo tipo, List<String> ingredientesIntolerables) throws TrabajoException;

    void subirPrecioPlato(String nombre, double porcentaje) throws TrabajoException;

}

