-- =====================================================================
-- SonidoSur Eventos (DSY1102) - Base de datos
-- Script ejecutable en mysql Workbench
-- =====================================================================

DROP DATABASE IF EXISTS sonidosur_eventos;
CREATE DATABASE sonidosur_eventos CHARACTER SET utf8mb4 COLLATE utf8mb4_spanish_ci;
USE sonidosur_eventos;

-- =====================================================================
-- Tablas de catálogos
-- =====================================================================

CREATE TABLE tipo_estado (
    id_estado           INT          NOT NULL,
    descripcion_estado  VARCHAR(30)  NOT NULL,
CONSTRAINT pk_tipo_estado PRIMARY KEY (id_estado),
CONSTRAINT uq_tipo_estado_descripcion UNIQUE (descripcion_estado)
);

CREATE TABLE tipo_equipo (
    id_tipo_equipo          INT          NOT NULL,
    descripcion_equipo      VARCHAR(30)  NOT NULL,
CONSTRAINT pk_tipo_equipo PRIMARY KEY (id_tipo_equipo),
CONSTRAINT uq_tipo_equipo_descripcion UNIQUE (descripcion_equipo)
);

CREATE TABLE tipo_cable (
    id_tipo_cable       INT          NOT NULL,
    descripcion_tipo    VARCHAR(20)  NOT NULL,
CONSTRAINT pk_tipo_cable PRIMARY KEY (id_tipo_cable),
CONSTRAINT uq_tipo_cable_descripcion UNIQUE (descripcion_tipo)
);

CREATE TABLE tipo_cliente (
    id_tipo_cliente         INT          NOT NULL,
    descripcion_cliente     VARCHAR(30)  NOT NULL,
CONSTRAINT pk_tipo_cliente PRIMARY KEY (id_tipo_cliente),
CONSTRAINT uq_tipo_cliente_descripcion UNIQUE (descripcion_cliente)
);

-- =====================================================================
-- Tabla cliente
-- =====================================================================

CREATE TABLE cliente (
    id                  INT           NOT NULL AUTO_INCREMENT,
    id_tipo_cliente     INT           NOT NULL,
    rut_cliente         INT           NOT NULL,
    dv_cliente          VARCHAR(1)    NOT NULL,
    nombre_cli          VARCHAR(25)   NOT NULL,
    apellido_cli        VARCHAR(25)   NOT NULL,
    celular_cliente     VARCHAR(9)    NOT NULL,
    correo_electronico  VARCHAR(100)  NOT NULL,
CONSTRAINT pk_cliente PRIMARY KEY (id),
CONSTRAINT fk_cliente_tipo FOREIGN KEY (id_tipo_cliente) REFERENCES tipo_cliente (id_tipo_cliente),
CONSTRAINT ck_cliente_rut CHECK (rut_cliente >= 10000000),
CONSTRAINT ck_cliente_dv CHECK (CHAR_LENGTH(TRIM(dv_cliente)) = 1),
CONSTRAINT ck_cliente_nombre_len CHECK (CHAR_LENGTH(TRIM(nombre_cli)) BETWEEN 3 AND 25),
CONSTRAINT ck_cliente_apellido_len CHECK (CHAR_LENGTH(TRIM(apellido_cli)) BETWEEN 3 AND 25),
CONSTRAINT ck_cliente_celular CHECK (celular_cliente REGEXP '^9[0-9]{8}$')
    );

-- =====================================================================
-- Tabla equipo
-- =====================================================================

CREATE TABLE equipo (
    id                INT           NOT NULL AUTO_INCREMENT,
    id_cliente        INT           NOT NULL,
    id_tipo_equipo    INT           NOT NULL,
    id_estado         INT           NOT NULL,
    codigo            VARCHAR(80)   NOT NULL,
    dias_arriendo     INT           NOT NULL,
    cantidad          INT           NOT NULL,
    pulgadas          DECIMAL(6,2)  NULL,
    id_tipo_cable     INT           NULL,
    watts             INT           NULL,
    cant_microfonos   INT           NULL,
    focos             INT           NULL,
    usa_dmx           BOOLEAN       NULL,
    requiere_operador BOOLEAN       NULL,
CONSTRAINT pk_equipo PRIMARY KEY (id),
CONSTRAINT fk_equipo_cliente FOREIGN KEY (id_cliente) REFERENCES cliente (id) ON DELETE CASCADE,
CONSTRAINT fk_equipo_tipo FOREIGN KEY (id_tipo_equipo) REFERENCES tipo_equipo (id_tipo_equipo),
CONSTRAINT fk_equipo_estado FOREIGN KEY (id_estado) REFERENCES tipo_estado (id_estado),
CONSTRAINT fk_equipo_cable FOREIGN KEY (id_tipo_cable) REFERENCES tipo_cable (id_tipo_cable),
CONSTRAINT ck_equipo_codigo_no_vacio CHECK (CHAR_LENGTH(TRIM(codigo)) > 0),
CONSTRAINT ck_equipo_dias CHECK (dias_arriendo BETWEEN 1 AND 15),
CONSTRAINT ck_equipo_cantidad CHECK (cantidad BETWEEN 1 AND 20),
CONSTRAINT ck_equipo_pulgadas CHECK (pulgadas IS NULL OR pulgadas BETWEEN 30 AND 150),
CONSTRAINT ck_equipo_watts CHECK (watts IS NULL OR watts BETWEEN 100 AND 2000),
CONSTRAINT ck_equipo_microfonos CHECK (cant_microfonos IS NULL OR cant_microfonos BETWEEN 0 AND 10),
CONSTRAINT ck_equipo_focos CHECK (focos IS NULL OR focos BETWEEN 1 AND 20)
);

-- =====================================================================
-- Datos iniciales de catálogos
-- =====================================================================

INSERT INTO tipo_estado (id_estado, descripcion_estado)
    VALUES  (1, 'REGISTRADO'),
            (2, 'ARRENDADO'),
            (3, 'DEVUELTO');

INSERT INTO tipo_equipo (id_tipo_equipo, descripcion_equipo)
    VALUES  (1, 'Visual'),
            (2, 'Sonido'),
            (3, 'Iluminación');

INSERT INTO tipo_cable (id_tipo_cable, descripcion_tipo)
    VALUES  (1, 'HDMI'),
            (2, 'DP'),
            (3, 'VGA');

INSERT INTO tipo_cliente (id_tipo_cliente, descripcion_cliente)
    VALUES  (1, 'PERSONA'),
            (2, 'EMPRESA');

