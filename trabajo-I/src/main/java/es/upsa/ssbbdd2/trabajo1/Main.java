package es.upsa.ssbbdd2.trabajo1;

import es.upsa.ssbbdd2.trabajo1.entities.City;
import es.upsa.ssbbdd2.trabajo1.json.JsonParser;
import es.upsa.ssbbdd2.trabajo1.json.jsonb.JsonbParser;
import es.upsa.ssbbdd2.trabajo1.json.jsonp.JsonpParser;
import es.upsa.ssbbdd2.trabajo1.ndjson.NdjsonIO;
import es.upsa.ssbbdd2.trabajo1.ndjson.NdjsonIOImpl;
import es.upsa.ssbbdd2.trabajo1.predicates.Predicates;
import es.upsa.ssbbdd2.trabajo1.usecase.UseCase;

import java.io.File;
import java.util.function.Predicate;

public class Main {

    public static void main(String[] args) throws Exception {

        File inputFile = new File("cities.ndjson");
        File outputJsonb = new File("cities_jsonb.ndjson");
        File outputJsonp = new File("cities_jsonp.ndjson");

        String apiKey = "e28742e16992f10b5a942b45c91a8e3e";

        Predicate<City> predicate = Predicates
                .cityBelongsTo("Castilla y León")
                .and(Predicates.cityHasPopulationGreaterThan(75_000));

        UseCase useCase = new UseCase(apiKey);

        System.out.println("Procesando con JSON-B...");
        JsonParser jsonbParser = new JsonbParser();
        NdjsonIO ndjsonIOJsonb = new NdjsonIOImpl(jsonbParser);
        useCase.execute(inputFile, predicate, outputJsonb, ndjsonIOJsonb, jsonbParser);
        System.out.println("Archivo generado: " + outputJsonb.getAbsolutePath());

        System.out.println("\nProcesando con JSON-P...");
        JsonParser jsonpParser = new JsonpParser();
        NdjsonIO ndjsonIOJsonp = new NdjsonIOImpl(jsonpParser);
        useCase.execute(inputFile, predicate, outputJsonp, ndjsonIOJsonp, jsonpParser);
        System.out.println("Archivo generado: " + outputJsonp.getAbsolutePath());

        System.out.println("\nProceso completado correctamente.");
    }
}
