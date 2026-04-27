DELETE FROM menu_platos;
DELETE FROM plato_ingredientes;
DELETE FROM platos;
DELETE FROM menus;
DELETE FROM ingredientes;

DROP TABLE menu_platos CASCADE;
DROP TABLE plato_ingredientes CASCADE;
DROP TABLE menus CASCADE;
DROP TABLE platos CASCADE;
DROP TABLE ingredientes CASCADE;

DROP SEQUENCE seq_menus;
DROP SEQUENCE seq_platos;
DROP SEQUENCE seq_ingredientes;

CREATE SEQUENCE seq_menus
    START WITH 1
    INCREMENT BY 1
    MINVALUE 1
    MAXVALUE 9999;

CREATE SEQUENCE seq_platos
    START WITH 1
    INCREMENT BY 1
    MINVALUE 1
    MAXVALUE 9999;

CREATE SEQUENCE seq_ingredientes
    START WITH 1
    INCREMENT BY 1
    MINVALUE 1
    MAXVALUE 9999;


CREATE TABLE ingredientes (
                              id INTEGER PRIMARY KEY DEFAULT nextval('seq_ingredientes'),
                              nombre VARCHAR(150) NOT NULL,
                              unidad VARCHAR(15) NOT NULL,
                              CONSTRAINT uk_ingredientes_nombre UNIQUE (nombre),
                              CONSTRAINT ch_ingredientes_unidad CHECK (unidad IN ('GRAMO', 'UNIDAD', 'CENTILITRO'))
);

CREATE TABLE platos (
                        id INTEGER PRIMARY KEY DEFAULT nextval('seq_platos'),
                        nombre VARCHAR(150) NOT NULL,
                        descripcion VARCHAR(450) NOT NULL,
                        precio NUMERIC(5,2) NOT NULL,
                        tipo VARCHAR(15) NOT NULL,
                        CONSTRAINT uk_platos_nombre UNIQUE (nombre),
                        CONSTRAINT ch_platos_tipo CHECK (tipo IN ('ENTRANTE', 'PRINCIPAL', 'POSTRE', 'INFANTIL'))
);

CREATE TABLE menus (
                       id INTEGER PRIMARY KEY DEFAULT nextval('seq_menus'),
                       nombre VARCHAR(100) NOT NULL,
                       precio NUMERIC(5,2) NOT NULL,
                       desde DATE NOT NULL,
                       hasta DATE NOT NULL,
                       CONSTRAINT uk_menus_nombre UNIQUE (nombre),
                       CONSTRAINT ch_menus_fechas CHECK (desde <= hasta)
);

CREATE TABLE menu_platos (
                             menu_id INTEGER NOT NULL,
                             plato_id INTEGER NOT NULL,
                             CONSTRAINT pk_menu_platos PRIMARY KEY (menu_id, plato_id),
                             CONSTRAINT fk_menu_platos_menu FOREIGN KEY (menu_id) REFERENCES menus(id) ON DELETE CASCADE,
                             CONSTRAINT fk_menu_platos_plato FOREIGN KEY (plato_id) REFERENCES platos(id) ON DELETE CASCADE
);

CREATE TABLE plato_ingredientes (
                                    plato_id INTEGER NOT NULL,
                                    ingrediente_id INTEGER NOT NULL,
                                    cantidad INTEGER NOT NULL,

                                    CONSTRAINT pk_plato_ingredientes PRIMARY KEY (plato_id, ingrediente_id),
                                    CONSTRAINT fk_plato_ingredientes_plato FOREIGN KEY (plato_id) REFERENCES platos(id) ON DELETE CASCADE,
                                    CONSTRAINT fk_plato_ingredientes_ingrediente FOREIGN KEY (ingrediente_id) REFERENCES ingredientes(id) ON DELETE CASCADE,
                                    CONSTRAINT ch_plato_ingredientes_cantidad CHECK (cantidad >= 1 AND cantidad <= 9999)
);

