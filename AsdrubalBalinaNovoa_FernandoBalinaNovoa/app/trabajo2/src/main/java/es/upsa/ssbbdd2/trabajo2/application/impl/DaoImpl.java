package es.upsa.ssbbdd2.trabajo2.application.impl;

import es.upsa.ssbbdd2.trabajo2.application.Dao;
import es.upsa.ssbbdd2.trabajo2.domain.entities.*;
import es.upsa.ssbbdd2.trabajo2.domain.exceptions.NotFoundException;
import es.upsa.ssbbdd2.trabajo2.domain.exceptions.TrabajoException;

import java.sql.*;
import java.sql.Date;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class DaoImpl implements Dao {

    private Connection connection;

    public DaoImpl(String url, String user, String password) throws TrabajoException {
        try {
            connection = DriverManager.getConnection(url, user, password);
        } catch (SQLException e) {
            throw new TrabajoException("Error conectando a PostgreSQL", e);
        }
    }

    @Override
    public void close() throws Exception {
        if (connection != null) {
            connection.close();
            connection = null;
        }
    }

    @Override
    public Ingrediente insertIngrediente(String nombre, UnidadMedia unidadMedia) throws TrabajoException {

        final String SQL = """
            INSERT INTO ingredientes (id, nombre, unidad)
            VALUES (nextval('seq_ingredientes'), ?, ?)
            ON CONFLICT (nombre) DO UPDATE SET unidad = EXCLUDED.unidad
            RETURNING id, unidad;
            """;

        try (PreparedStatement stmt = connection.prepareStatement(SQL)) {
            stmt.setString(1, nombre);
            stmt.setString(2, unidadMedia.toString());

            try (ResultSet rs = stmt.executeQuery()) {
                if (!rs.next()) throw new TrabajoException("No se devolvió id al insertar ingrediente");

                return Ingrediente.builder()
                        .withId(rs.getInt("id"))
                        .withNombre(nombre)
                        .withUnidad(UnidadMedia.valueOf(rs.getString("unidad")))
                        .build();
            }
        } catch (SQLException e) {
            throw new TrabajoException("Error al insertar ingrediente", e);
        }
    }

    @Override
    public Plato insertPlato(String nombre, String descripcion, double precio, Tipo tipo,
                             List<CantidadIngrediente> cantidadesIngredientes) throws TrabajoException {

        final String SQL_INSERT_PLATO = """
            INSERT INTO platos (id, nombre, descripcion, precio, tipo)
            VALUES (nextval('seq_platos'), ?, ?, ?, ?)
            RETURNING id;
            """;

        final String SQL_FIND_ING = """
            SELECT id, nombre, unidad
            FROM ingredientes
            WHERE nombre = ?;
            """;

        final String SQL_INSERT_PI = """
            INSERT INTO plato_ingredientes (plato_id, ingrediente_id, cantidad)
            VALUES (?, ?, ?);
            """;

        final String SQL_DELETE_PLATO = "DELETE FROM platos WHERE id = ?;";

        if (cantidadesIngredientes == null || cantidadesIngredientes.isEmpty()) {
            throw new TrabajoException("La lista de ingredientes no puede estar vacía");
        }

        List<Ingrediente> ingredientesBD = new ArrayList<>();

        try (PreparedStatement findIngStmt = connection.prepareStatement(SQL_FIND_ING)) {

            for (CantidadIngrediente ci : cantidadesIngredientes) {
                if (ci == null || ci.getNombre() == null) {
                    throw new TrabajoException("CantidadIngrediente inválido (nombre null)");
                }

                findIngStmt.setString(1, ci.getNombre());
                try (ResultSet rs = findIngStmt.executeQuery()) {
                    if (!rs.next()) {
                        throw new NotFoundException("No existe el ingrediente: " + ci.getNombre());
                    }

                    Ingrediente ing = Ingrediente.builder()
                            .withId(rs.getInt("id"))
                            .withNombre(rs.getString("nombre"))
                            .withUnidad(UnidadMedia.valueOf(rs.getString("unidad")))
                            .build();

                    ingredientesBD.add(ing);
                }
            }

        } catch (SQLException e) {
            throw new TrabajoException("Error validando ingredientes", e);
        }

        int platoId;
        try (PreparedStatement platoStmt = connection.prepareStatement(SQL_INSERT_PLATO)) {
            platoStmt.setString(1, nombre);
            platoStmt.setString(2, descripcion);
            platoStmt.setDouble(3, precio);
            platoStmt.setString(4, tipo.toString());

            try (ResultSet rs = platoStmt.executeQuery()) {
                if (!rs.next()) throw new TrabajoException("No se devolvió id al insertar plato");
                platoId = rs.getInt("id");
            }

        } catch (SQLException e) {
            throw new TrabajoException("Error al insertar plato", e);
        }

        try (PreparedStatement insertPiStmt = connection.prepareStatement(SQL_INSERT_PI)) {

            for (int i = 0; i < cantidadesIngredientes.size(); i++) {
                CantidadIngrediente ci = cantidadesIngredientes.get(i);
                Ingrediente ing = ingredientesBD.get(i);

                insertPiStmt.setInt(1, platoId);
                insertPiStmt.setInt(2, ing.getId());
                insertPiStmt.setInt(3, ci.getCantidad());
                insertPiStmt.executeUpdate();
            }

        } catch (SQLException e) {
            try (PreparedStatement del = connection.prepareStatement(SQL_DELETE_PLATO)) {
                del.setInt(1, platoId);
                del.executeUpdate();
            } catch (SQLException ignored) {}
            throw new TrabajoException("Error al insertar relaciones plato_ingredientes", e);
        }

        List<Compuesto> compuestos = new ArrayList<>();
        for (int i = 0; i < cantidadesIngredientes.size(); i++) {
            CantidadIngrediente ci = cantidadesIngredientes.get(i);
            Ingrediente ing = ingredientesBD.get(i);

            compuestos.add(
                    Compuesto.builder()
                            .withIngrediente(ing)
                            .withCantidad(ci.getCantidad())
                            .build()
            );
        }

        return Plato.builder()
                .withId(platoId)
                .withNombre(nombre)
                .withDescripcion(descripcion)
                .withPrecio(precio)
                .withTipo(tipo)
                .withCompuestos(compuestos)
                .build();
    }

    @Override
    public Menu insertMenu(String nombre, LocalDate desde, LocalDate hasta, List<String> platos) throws TrabajoException {

        final String SQL_GET_PLATO = """
            SELECT id, precio, tipo, nombre, descripcion
            FROM platos
            WHERE nombre = ?;
            """;

        final String SQL_INSERT_MENU = """
            INSERT INTO menus (id, nombre, precio, desde, hasta)
            VALUES (nextval('seq_menus'), ?, ?, ?, ?)
            RETURNING id;
            """;

        final String SQL_INSERT_MP = "INSERT INTO menu_platos (menu_id, plato_id) VALUES (?, ?);";
        final String SQL_DELETE_MENU = "DELETE FROM menus WHERE id = ?;";

        if (platos == null || platos.isEmpty()) {
            throw new TrabajoException("La lista de platos no puede estar vacía");
        }

        List<Integer> platoIds = new ArrayList<>();
        double suma = 0.0;

        Map<Tipo, List<Plato>> platosPorTipo = new EnumMap<>(Tipo.class);
        platosPorTipo.put(Tipo.ENTRANTE, new ArrayList<>());
        platosPorTipo.put(Tipo.PRINCIPAL, new ArrayList<>());
        platosPorTipo.put(Tipo.POSTRE, new ArrayList<>());

        try (PreparedStatement getPlatoStmt = connection.prepareStatement(SQL_GET_PLATO)) {
            for (String nombrePlato : platos) {
                getPlatoStmt.setString(1, nombrePlato);
                try (ResultSet rs = getPlatoStmt.executeQuery()) {
                    if (!rs.next()) throw new NotFoundException("No existe el plato: " + nombrePlato);

                    int platoId = rs.getInt("id");
                    double precioPlato = rs.getDouble("precio");
                    Tipo tipoPlato = Tipo.valueOf(rs.getString("tipo"));

                    platoIds.add(platoId);
                    suma += precioPlato;

                    if (tipoPlato == Tipo.ENTRANTE || tipoPlato == Tipo.PRINCIPAL || tipoPlato == Tipo.POSTRE) {
                        platosPorTipo.get(tipoPlato).add(
                                Plato.builder()
                                        .withId(platoId)
                                        .withNombre(rs.getString("nombre"))
                                        .withDescripcion(rs.getString("descripcion"))
                                        .withPrecio(precioPlato)
                                        .withTipo(tipoPlato)
                                        .withCompuestos(null)
                                        .build()
                        );
                    }
                }
            }
        } catch (SQLException e) {
            throw new TrabajoException("Error validando platos del menú", e);
        }

        double precioMenu = suma * 0.75;

        int menuId;
        try (PreparedStatement menuStmt = connection.prepareStatement(SQL_INSERT_MENU)) {
            menuStmt.setString(1, nombre);
            menuStmt.setDouble(2, precioMenu);
            menuStmt.setDate(3, Date.valueOf(desde));
            menuStmt.setDate(4, Date.valueOf(hasta));

            try (ResultSet rs = menuStmt.executeQuery()) {
                if (!rs.next()) throw new TrabajoException("No se devolvió id al insertar menú");
                menuId = rs.getInt("id");
            }
        } catch (SQLException e) {
            throw new TrabajoException("Error al insertar menú", e);
        }

        try (PreparedStatement mpStmt = connection.prepareStatement(SQL_INSERT_MP)) {
            for (int platoId : platoIds) {
                mpStmt.setInt(1, menuId);
                mpStmt.setInt(2, platoId);
                mpStmt.executeUpdate();
            }
        } catch (SQLException e) {
            try (PreparedStatement del = connection.prepareStatement(SQL_DELETE_MENU)) {
                del.setInt(1, menuId);
                del.executeUpdate();
            } catch (SQLException ignored) {}
            throw new TrabajoException("Error al insertar relaciones menu_platos", e);
        }

        return Menu.builder()
                .withId(menuId)
                .withNombre(nombre)
                .withPrecio(precioMenu)
                .withDesde(desde)
                .withHasta(hasta)
                .withPlatos(new ArrayList<>(platos))
                .withPlatosPorTipo(platosPorTipo)
                .build();
    }

    @Override
    public List<Menu> buscarMenu(LocalDate fecha) throws TrabajoException {

        final String SQL = """
            SELECT m.id AS menu_id, m.nombre AS menu_nombre, m.precio AS menu_precio, m.desde, m.hasta,
                   p.id AS plato_id, p.nombre AS plato_nombre, p.descripcion AS plato_descripcion,
                   p.precio AS plato_precio, p.tipo AS plato_tipo
            FROM menus m
            JOIN menu_platos mp ON m.id = mp.menu_id
            JOIN platos p ON mp.plato_id = p.id
            WHERE ? BETWEEN m.desde AND m.hasta
            ORDER BY m.id, p.tipo, p.nombre;
            """;

        try (PreparedStatement stmt = connection.prepareStatement(SQL)) {
            stmt.setDate(1, Date.valueOf(fecha));

            try (ResultSet rs = stmt.executeQuery()) {
                List<Menu> menus = new ArrayList<>();
                Menu currentMenu = null;
                Integer lastMenuId = null;

                while (rs.next()) {
                    int menuId = rs.getInt("menu_id");

                    if (lastMenuId == null || menuId != lastMenuId) {
                        Map<Tipo, List<Plato>> map = new EnumMap<>(Tipo.class);
                        map.put(Tipo.ENTRANTE, new ArrayList<>());
                        map.put(Tipo.PRINCIPAL, new ArrayList<>());
                        map.put(Tipo.POSTRE, new ArrayList<>());

                        currentMenu = Menu.builder()
                                .withId(menuId)
                                .withNombre(rs.getString("menu_nombre"))
                                .withPrecio(rs.getDouble("menu_precio"))
                                .withDesde(rs.getDate("desde").toLocalDate())
                                .withHasta(rs.getDate("hasta").toLocalDate())
                                .withPlatos(new ArrayList<>())
                                .withPlatosPorTipo(map)
                                .build();

                        menus.add(currentMenu);
                        lastMenuId = menuId;
                    }

                    String nombrePlato = rs.getString("plato_nombre");
                    currentMenu.getPlatos().add(nombrePlato);

                    Tipo tipoPlato = Tipo.valueOf(rs.getString("plato_tipo"));
                    if (tipoPlato == Tipo.ENTRANTE || tipoPlato == Tipo.PRINCIPAL || tipoPlato == Tipo.POSTRE) {
                        currentMenu.getPlatosPorTipo().get(tipoPlato).add(
                                Plato.builder()
                                        .withId(rs.getInt("plato_id"))
                                        .withNombre(nombrePlato)
                                        .withDescripcion(rs.getString("plato_descripcion"))
                                        .withPrecio(rs.getDouble("plato_precio"))
                                        .withTipo(tipoPlato)
                                        .withCompuestos(null)
                                        .build()
                        );
                    }
                }
                return menus;
            }
        } catch (SQLException e) {
            throw new TrabajoException("Error al buscar menús", e);
        }
    }

    @Override
    public List<Plato> buscarPlatoConIntolerancias(Tipo tipo, List<String> ingredientesIntolerables) throws TrabajoException {

        if (ingredientesIntolerables == null || ingredientesIntolerables.isEmpty()) {
            final String SQL_ALL = """
                SELECT id, nombre, descripcion, precio, tipo
                FROM platos
                WHERE tipo = ?;
                """;
            try (PreparedStatement stmt = connection.prepareStatement(SQL_ALL)) {
                stmt.setString(1, tipo.toString());
                try (ResultSet rs = stmt.executeQuery()) {
                    List<Plato> out = new ArrayList<>();
                    while (rs.next()) {
                        out.add(Plato.builder()
                                .withId(rs.getInt("id"))
                                .withNombre(rs.getString("nombre"))
                                .withDescripcion(rs.getString("descripcion"))
                                .withPrecio(rs.getDouble("precio"))
                                .withTipo(Tipo.valueOf(rs.getString("tipo")))
                                .withCompuestos(null)
                                .build());
                    }
                    return out;
                }
            } catch (SQLException e) {
                throw new TrabajoException("Error al buscar platos", e);
            }
        }

        String placeholders = ingredientesIntolerables.stream().map(x -> "?").collect(Collectors.joining(","));
        final String SQL = """
                SELECT DISTINCT p.id, p.nombre, p.descripcion, p.precio, p.tipo
                FROM platos p
                WHERE p.tipo = ? AND p.id NOT IN (
                    SELECT pi.plato_id
                    FROM plato_ingredientes pi
                    JOIN ingredientes i ON pi.ingrediente_id = i.id
                    WHERE i.nombre IN (%s)
                );
                """.formatted(placeholders);

        try (PreparedStatement stmt = connection.prepareStatement(SQL)) {
            stmt.setString(1, tipo.toString());
            for (int i = 0; i < ingredientesIntolerables.size(); i++) {
                stmt.setString(i + 2, ingredientesIntolerables.get(i));
            }

            try (ResultSet rs = stmt.executeQuery()) {
                List<Plato> out = new ArrayList<>();
                while (rs.next()) {
                    out.add(Plato.builder()
                            .withId(rs.getInt("id"))
                            .withNombre(rs.getString("nombre"))
                            .withDescripcion(rs.getString("descripcion"))
                            .withPrecio(rs.getDouble("precio"))
                            .withTipo(Tipo.valueOf(rs.getString("tipo")))
                            .withCompuestos(null)
                            .build());
                }
                return out;
            }
        } catch (SQLException e) {
            throw new TrabajoException("Error al buscar platos con intolerancias", e);
        }
    }

    @Override
    public void updatePrecioPlato(String nombre, double porcentaje) throws TrabajoException {
        if (porcentaje < 0 || porcentaje > 1) {
            throw new IllegalArgumentException("El porcentaje debe estar entre 0 y 1.");
        }

        final String SQL_UPDATE_PLATO = """
                UPDATE platos
                SET precio = precio + (precio * ?)
                WHERE nombre = ?;
                """;

        final String SQL_UPDATE_MENUS = """
                UPDATE menus
                SET precio = (
                    SELECT SUM(p.precio) * 0.75
                    FROM platos p
                    JOIN menu_platos mp ON p.id = mp.plato_id
                    WHERE mp.menu_id = menus.id
                )
                WHERE EXISTS (
                    SELECT 1
                    FROM menu_platos mp
                    JOIN platos p ON mp.plato_id = p.id
                    WHERE p.nombre = ? AND mp.menu_id = menus.id
                );
                """;

        try (PreparedStatement upPlato = connection.prepareStatement(SQL_UPDATE_PLATO);
             PreparedStatement upMenus = connection.prepareStatement(SQL_UPDATE_MENUS)) {

            upPlato.setDouble(1, porcentaje);
            upPlato.setString(2, nombre);
            int rows = upPlato.executeUpdate();
            if (rows == 0) {
                throw new NotFoundException("No existe el plato: " + nombre);
            }

            upMenus.setString(1, nombre);
            upMenus.executeUpdate();

        } catch (SQLException e) {
            throw new TrabajoException("Error al actualizar precio del plato", e);
        }
    }

}
