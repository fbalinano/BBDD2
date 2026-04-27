package es.upsa.ssbbdd2.trabajo2;

import es.upsa.ssbbdd2.trabajo2.application.Dao;
import es.upsa.ssbbdd2.trabajo2.application.Trabajo2UseCases;
import es.upsa.ssbbdd2.trabajo2.application.impl.DaoImpl;
import es.upsa.ssbbdd2.trabajo2.application.impl.Trabajo2UseCasesImpl;
import es.upsa.ssbbdd2.trabajo2.domain.entities.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Main {

    public static void main(String[] args) throws Exception {

        try (Dao dao = new DaoImpl(
                "jdbc:postgresql://localhost:5432/upsa",
                "system",
                "manager"
        )) {

            Trabajo2UseCases useCases = Trabajo2UseCasesImpl.builder()
                    .withDao(dao)
                    .build();

            Ingrediente harina = useCases.registrarIngrediente("Harina", UnidadMedia.GRAMO);
            Ingrediente jamonYork = useCases.registrarIngrediente("Jamón York", UnidadMedia.GRAMO);
            Ingrediente queso = useCases.registrarIngrediente("Queso", UnidadMedia.GRAMO);
            Ingrediente agua = useCases.registrarIngrediente("Agua", UnidadMedia.CENTILITRO);
            Ingrediente lentejas = useCases.registrarIngrediente("Lentejas", UnidadMedia.GRAMO);
            Ingrediente nata = useCases.registrarIngrediente("Nata montada", UnidadMedia.GRAMO);
            Ingrediente chocolate = useCases.registrarIngrediente("Chocolate", UnidadMedia.GRAMO);
            Ingrediente bizcocho = useCases.registrarIngrediente("Bizcocho", UnidadMedia.GRAMO);
            Ingrediente azucar = useCases.registrarIngrediente("Azúcar", UnidadMedia.GRAMO);
            Ingrediente pollo = useCases.registrarIngrediente("Pollo", UnidadMedia.GRAMO);
            Ingrediente lechuga = useCases.registrarIngrediente("Lechuga", UnidadMedia.GRAMO);
            Ingrediente tomate = useCases.registrarIngrediente("Tomate", UnidadMedia.GRAMO);
            Ingrediente quesoCheddar = useCases.registrarIngrediente("Queso cheddar", UnidadMedia.GRAMO);
            Ingrediente patata = useCases.registrarIngrediente("Patata", UnidadMedia.GRAMO);
            Ingrediente huevo = useCases.registrarIngrediente("Huevo", UnidadMedia.UNIDAD);
            Ingrediente panHamburguesa = useCases.registrarIngrediente("Pan de hamburguesa", UnidadMedia.UNIDAD);
            Ingrediente zanahoria = useCases.registrarIngrediente("Zanahoria", UnidadMedia.GRAMO);
            Ingrediente calabaza = useCases.registrarIngrediente("Calabaza", UnidadMedia.GRAMO);
            Ingrediente manzana = useCases.registrarIngrediente("Manzana", UnidadMedia.UNIDAD);
            Ingrediente platano = useCases.registrarIngrediente("Plátano", UnidadMedia.UNIDAD);
            Ingrediente leche = useCases.registrarIngrediente("Leche", UnidadMedia.CENTILITRO);

            List<CantidadIngrediente> compLentejas = new ArrayList<>();
            compLentejas.add(CantidadIngrediente.builder().withNombre(agua.getNombre()).withCantidad(30).build());
            compLentejas.add(CantidadIngrediente.builder().withNombre(lentejas.getNombre()).withCantidad(60).build());
            Plato lentejasAbuela = useCases.registrarPlato("Lentejas de la abuela", "Plato tradicional.", 4.99, Tipo.ENTRANTE, compLentejas);

            List<CantidadIngrediente> compTosta = new ArrayList<>();
            compTosta.add(CantidadIngrediente.builder().withNombre(harina.getNombre()).withCantidad(80).build());
            compTosta.add(CantidadIngrediente.builder().withNombre(agua.getNombre()).withCantidad(10).build());
            compTosta.add(CantidadIngrediente.builder().withNombre(queso.getNombre()).withCantidad(40).build());
            compTosta.add(CantidadIngrediente.builder().withNombre(tomate.getNombre()).withCantidad(50).build());
            Plato tostaQuesoTomate = useCases.registrarPlato("Tosta de queso y tomate", "Entrante ligero.", 3.50, Tipo.ENTRANTE, compTosta);

            List<CantidadIngrediente> compCremaCalabaza = new ArrayList<>();
            compCremaCalabaza.add(CantidadIngrediente.builder().withNombre(calabaza.getNombre()).withCantidad(200).build());
            compCremaCalabaza.add(CantidadIngrediente.builder().withNombre(agua.getNombre()).withCantidad(50).build());
            Plato cremaCalabaza = useCases.registrarPlato("Crema de calabaza", "Suave y caliente.", 3.80, Tipo.ENTRANTE, compCremaCalabaza);

            List<CantidadIngrediente> compEnsaladaVerde = new ArrayList<>();
            compEnsaladaVerde.add(CantidadIngrediente.builder().withNombre(lechuga.getNombre()).withCantidad(60).build());
            compEnsaladaVerde.add(CantidadIngrediente.builder().withNombre(tomate.getNombre()).withCantidad(40).build());
            Plato ensaladaVerde = useCases.registrarPlato("Ensalada verde", "Fresca y ligera.", 3.20, Tipo.ENTRANTE, compEnsaladaVerde);

            List<CantidadIngrediente> compSopaVerduras = new ArrayList<>();
            compSopaVerduras.add(CantidadIngrediente.builder().withNombre(agua.getNombre()).withCantidad(60).build());
            compSopaVerduras.add(CantidadIngrediente.builder().withNombre(zanahoria.getNombre()).withCantidad(40).build());
            compSopaVerduras.add(CantidadIngrediente.builder().withNombre(patata.getNombre()).withCantidad(50).build());
            Plato sopaVerduras = useCases.registrarPlato("Sopa de verduras", "Caldo con verduras.", 3.60, Tipo.ENTRANTE, compSopaVerduras);

            List<CantidadIngrediente> compPizza = new ArrayList<>();
            compPizza.add(CantidadIngrediente.builder().withNombre(harina.getNombre()).withCantidad(123).build());
            compPizza.add(CantidadIngrediente.builder().withNombre(jamonYork.getNombre()).withCantidad(50).build());
            compPizza.add(CantidadIngrediente.builder().withNombre(queso.getNombre()).withCantidad(50).build());
            Plato pizzaMaravilla = useCases.registrarPlato("Pizza Maravilla", "Pizza clásica.", 12.30, Tipo.PRINCIPAL, compPizza);

            List<CantidadIngrediente> compCangreburger = new ArrayList<>();
            compCangreburger.add(CantidadIngrediente.builder().withNombre(pollo.getNombre()).withCantidad(200).build());
            compCangreburger.add(CantidadIngrediente.builder().withNombre(panHamburguesa.getNombre()).withCantidad(2).build());
            compCangreburger.add(CantidadIngrediente.builder().withNombre(lechuga.getNombre()).withCantidad(30).build());
            compCangreburger.add(CantidadIngrediente.builder().withNombre(tomate.getNombre()).withCantidad(50).build());
            compCangreburger.add(CantidadIngrediente.builder().withNombre(quesoCheddar.getNombre()).withCantidad(20).build());
            Plato cangreburgerPlato = useCases.registrarPlato("Cangreburger", "Hamburguesa especial.", 20.00, Tipo.PRINCIPAL, compCangreburger);

            List<CantidadIngrediente> compEnsaladaPollo = new ArrayList<>();
            compEnsaladaPollo.add(CantidadIngrediente.builder().withNombre(pollo.getNombre()).withCantidad(150).build());
            compEnsaladaPollo.add(CantidadIngrediente.builder().withNombre(lechuga.getNombre()).withCantidad(60).build());
            compEnsaladaPollo.add(CantidadIngrediente.builder().withNombre(tomate.getNombre()).withCantidad(70).build());
            Plato ensaladaPollo = useCases.registrarPlato("Ensalada de pollo", "Sin quesos.", 9.40, Tipo.PRINCIPAL, compEnsaladaPollo);

            List<CantidadIngrediente> compPechuga = new ArrayList<>();
            compPechuga.add(CantidadIngrediente.builder().withNombre(pollo.getNombre()).withCantidad(200).build());
            Plato pechugaPlancha = useCases.registrarPlato("Pechuga a la plancha", "Simple y sana.", 10.20, Tipo.PRINCIPAL, compPechuga);

            List<CantidadIngrediente> compLasagna = new ArrayList<>();
            compLasagna.add(CantidadIngrediente.builder().withNombre(harina.getNombre()).withCantidad(80).build());
            compLasagna.add(CantidadIngrediente.builder().withNombre(tomate.getNombre()).withCantidad(60).build());
            compLasagna.add(CantidadIngrediente.builder().withNombre(queso.getNombre()).withCantidad(50).build());
            Plato lasagnaVegetal = useCases.registrarPlato("Lasaña vegetal", "Verduras con pasta.", 11.10, Tipo.PRINCIPAL, compLasagna);

            List<CantidadIngrediente> compTarta = new ArrayList<>();
            compTarta.add(CantidadIngrediente.builder().withNombre(nata.getNombre()).withCantidad(50).build());
            compTarta.add(CantidadIngrediente.builder().withNombre(chocolate.getNombre()).withCantidad(20).build());
            compTarta.add(CantidadIngrediente.builder().withNombre(bizcocho.getNombre()).withCantidad(30).build());
            compTarta.add(CantidadIngrediente.builder().withNombre(azucar.getNombre()).withCantidad(10).build());
            Plato tartaCondesa = useCases.registrarPlato("Tarta Helada Condesa", "Postre clásico.", 7.99, Tipo.POSTRE, compTarta);

            List<CantidadIngrediente> compBizcocho = new ArrayList<>();
            compBizcocho.add(CantidadIngrediente.builder().withNombre(bizcocho.getNombre()).withCantidad(80).build());
            compBizcocho.add(CantidadIngrediente.builder().withNombre(azucar.getNombre()).withCantidad(20).build());
            Plato bizcochoCasero = useCases.registrarPlato("Bizcocho casero", "Tradicional.", 3.50, Tipo.POSTRE, compBizcocho);

            List<CantidadIngrediente> compMousse = new ArrayList<>();
            compMousse.add(CantidadIngrediente.builder().withNombre(chocolate.getNombre()).withCantidad(40).build());
            compMousse.add(CantidadIngrediente.builder().withNombre(nata.getNombre()).withCantidad(30).build());
            Plato mousseChocolate = useCases.registrarPlato("Mousse de chocolate", "Suave.", 4.20, Tipo.POSTRE, compMousse);

            List<CantidadIngrediente> compFruta = new ArrayList<>();
            compFruta.add(CantidadIngrediente.builder().withNombre(manzana.getNombre()).withCantidad(1).build());
            compFruta.add(CantidadIngrediente.builder().withNombre(platano.getNombre()).withCantidad(1).build());
            Plato frutaVariada = useCases.registrarPlato("Fruta variada", "Fresca.", 3.00, Tipo.POSTRE, compFruta);

            List<CantidadIngrediente> compNatillas = new ArrayList<>();
            compNatillas.add(CantidadIngrediente.builder().withNombre(leche.getNombre()).withCantidad(30).build());
            compNatillas.add(CantidadIngrediente.builder().withNombre(azucar.getNombre()).withCantidad(15).build());
            Plato natillas = useCases.registrarPlato("Natillas", "Caseras.", 3.80, Tipo.POSTRE, compNatillas);

            List<CantidadIngrediente> compNuggets = new ArrayList<>();
            compNuggets.add(CantidadIngrediente.builder().withNombre(pollo.getNombre()).withCantidad(180).build());
            compNuggets.add(CantidadIngrediente.builder().withNombre(harina.getNombre()).withCantidad(60).build());
            compNuggets.add(CantidadIngrediente.builder().withNombre(huevo.getNombre()).withCantidad(1).build());
            compNuggets.add(CantidadIngrediente.builder().withNombre(patata.getNombre()).withCantidad(200).build());
            Plato nuggets = useCases.registrarPlato("Nuggets con patatas", "Infantil.", 8.50, Tipo.INFANTIL, compNuggets);

            List<CantidadIngrediente> compMiniPizza = new ArrayList<>();
            compMiniPizza.add(CantidadIngrediente.builder().withNombre(harina.getNombre()).withCantidad(60).build());
            compMiniPizza.add(CantidadIngrediente.builder().withNombre(tomate.getNombre()).withCantidad(40).build());
            compMiniPizza.add(CantidadIngrediente.builder().withNombre(queso.getNombre()).withCantidad(40).build());
            Plato miniPizza = useCases.registrarPlato("Mini pizza infantil", "Pequeña.", 6.50, Tipo.INFANTIL, compMiniPizza);

            List<CantidadIngrediente> compHamburguesaInf = new ArrayList<>();
            compHamburguesaInf.add(CantidadIngrediente.builder().withNombre(panHamburguesa.getNombre()).withCantidad(1).build());
            compHamburguesaInf.add(CantidadIngrediente.builder().withNombre(pollo.getNombre()).withCantidad(120).build());
            compHamburguesaInf.add(CantidadIngrediente.builder().withNombre(queso.getNombre()).withCantidad(30).build());
            Plato hamburguesaInf = useCases.registrarPlato("Hamburguesa infantil", "Para niños.", 7.00, Tipo.INFANTIL, compHamburguesaInf);

            List<CantidadIngrediente> compPasta = new ArrayList<>();
            compPasta.add(CantidadIngrediente.builder().withNombre(harina.getNombre()).withCantidad(80).build());
            compPasta.add(CantidadIngrediente.builder().withNombre(tomate.getNombre()).withCantidad(50).build());
            Plato pastaTomate = useCases.registrarPlato("Pasta con tomate", "Simple.", 6.00, Tipo.INFANTIL, compPasta);

            List<CantidadIngrediente> compTortilla = new ArrayList<>();
            compTortilla.add(CantidadIngrediente.builder().withNombre(huevo.getNombre()).withCantidad(2).build());
            Plato tortilla = useCases.registrarPlato("Tortilla francesa", "Clásica.", 5.50, Tipo.INFANTIL, compTortilla);

            LocalDate desde = LocalDate.of(2025, 11, 1);
            LocalDate hasta = LocalDate.of(2026, 2, 1);

            useCases.registrarMenu("Menú 1", desde, hasta,
                    List.of(lentejasAbuela.getNombre(), pizzaMaravilla.getNombre(), tartaCondesa.getNombre()));

            useCases.registrarMenu("Menú 2", desde, hasta,
                    List.of(tostaQuesoTomate.getNombre(), ensaladaPollo.getNombre(), mousseChocolate.getNombre()));

            useCases.registrarMenu("Menú 3", desde, hasta,
                    List.of(cremaCalabaza.getNombre(), lasagnaVegetal.getNombre(), frutaVariada.getNombre()));

            LocalDate fechaConsulta = LocalDate.of(2026, 1, 9);
            List<Menu> menus = useCases.buscarMenu(fechaConsulta);

            System.out.println("Menús disponibles:\n");

            for (Menu menu : menus) {
                System.out.println("Menú: " + menu.getNombre());
                System.out.println(" Precio: " + menu.getPrecio());
                System.out.println(" Platos:");

                Map<Tipo, List<Plato>> map = menu.getPlatosPorTipo();
                printTipo(map, Tipo.ENTRANTE);
                printTipo(map, Tipo.PRINCIPAL);
                printTipo(map, Tipo.POSTRE);

                System.out.println();
            }

            String intolerancia = "Queso";
            String intolerancia2 = "Queso cheddar";
            List<String> intolerancias = List.of(intolerancia, intolerancia2);
            String tipoPlato = "PRINCIPAL";

            System.out.println("Platos de tipo " + tipoPlato + " sin " + intolerancias + ":\n");
            List<Plato> sinQuesos = useCases.buscarPlatoConIntolerancias(Tipo.valueOf(tipoPlato), intolerancias);
            for (Plato p : sinQuesos) {
                System.out.println(p.getNombre());
            }

            String platoPrecioAumentado = "Pizza Maravilla";
            double porcentaje = 0.8;
            double porciento = porcentaje * 100;

            System.out.println("\nSubiendo precio de " + platoPrecioAumentado + " (+" + porciento + "%)\n");
            useCases.subirPrecioPlato(platoPrecioAumentado, porcentaje);

            List<Menu> menusActualizados = useCases.buscarMenu(fechaConsulta);

            System.out.println("\nMenús tras subir el precio:\n");
            for (Menu m : menusActualizados) {
                System.out.println("Menú: " + m.getNombre());
                System.out.println(" Precio: " + m.getPrecio());
                System.out.println();
            }
        }
    }

    private static void printTipo(Map<Tipo, List<Plato>> platosPorTipo, Tipo tipo) {
        System.out.println(" " + tipo + ":");
        List<Plato> lista = (platosPorTipo == null) ? List.of() : platosPorTipo.getOrDefault(tipo, List.of());
        for (Plato p : lista) {
            System.out.println("  " + p.getNombre());
        }
    }
}
