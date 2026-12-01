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
    l
    id_tipo_cliente         INT          NOT NULL,
    descripcion_cliente     VARCHAR(30)  NOT NULL,
CONSTRAINT pk_tipo_cliente PRIMARY KEY (id_tipo_cliente),
CONSTRAINT uq_tipo_cliente_descripcion UNIQUE (descripcion_cliente)
);