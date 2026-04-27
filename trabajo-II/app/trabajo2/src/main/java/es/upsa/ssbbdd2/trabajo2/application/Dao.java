package es.upsa.ssbbdd2.trabajo2.application;

import es.upsa.ssbbdd2.trabajo2.domain.entities.*;
import es.upsa.ssbbdd2.trabajo2.domain.exceptions.TrabajoException;

import java.time.LocalDate;
import java.util.List;

public interface Dao extends AutoCloseable {

    Ingrediente insertIngrediente(String nombre, UnidadMedia unidadMedia) throws TrabajoException;

    Plato insertPlato(String nombre, String descripcion, double precio, Tipo tipo, List<CantidadIngrediente> ingredientes) throws TrabajoException;

    Menu insertMenu(String nombre, LocalDate desde, LocalDate hasta, List<String> platos) throws TrabajoException;

    List<Menu> buscarMenu(LocalDate fecha) throws TrabajoException;

    List<Plato> buscarPlatoConIntolerancias(Tipo tipo, List<String> ingredientesIntolerables) throws TrabajoException;

    void updatePrecioPlato(String nombre, double porcentaje) throws TrabajoException;
}
