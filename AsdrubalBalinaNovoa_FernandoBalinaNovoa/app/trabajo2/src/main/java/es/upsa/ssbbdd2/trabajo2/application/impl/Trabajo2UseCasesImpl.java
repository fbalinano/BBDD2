package es.upsa.ssbbdd2.trabajo2.application.impl;

import es.upsa.ssbbdd2.trabajo2.application.Dao;
import es.upsa.ssbbdd2.trabajo2.application.Trabajo2UseCases;
import es.upsa.ssbbdd2.trabajo2.domain.entities.*;
import es.upsa.ssbbdd2.trabajo2.domain.exceptions.TrabajoException;
import lombok.Builder;

import java.time.LocalDate;
import java.util.List;

@Builder(setterPrefix = "with")
public class Trabajo2UseCasesImpl implements Trabajo2UseCases {

    private Dao dao;

    @Override
    public Ingrediente registrarIngrediente(String nombre, UnidadMedia unidadMedia) throws TrabajoException {
        return dao.insertIngrediente(nombre, unidadMedia);
    }

    @Override
    public Plato registrarPlato(String nombre, String descripcion, double precio, Tipo tipo,
                                List<CantidadIngrediente> cantidadesIngredientes) throws TrabajoException {
        return dao.insertPlato(nombre, descripcion, precio, tipo, cantidadesIngredientes);
    }

    @Override
    public Menu registrarMenu(String nombre, LocalDate desde, LocalDate hasta, List<String> platos) throws TrabajoException {
        return dao.insertMenu(nombre, desde, hasta, platos);
    }

    @Override
    public List<Menu> buscarMenu(LocalDate fecha) throws TrabajoException {
        return dao.buscarMenu(fecha);
    }

    @Override
    public List<Plato> buscarPlatoConIntolerancias(Tipo tipo, List<String> ingredientesIntolerables) throws TrabajoException {
        return dao.buscarPlatoConIntolerancias(tipo, ingredientesIntolerables);
    }

    @Override
    public void subirPrecioPlato(String nombre, double porcentaje) throws TrabajoException {
        dao.updatePrecioPlato(nombre, porcentaje);
    }
}
