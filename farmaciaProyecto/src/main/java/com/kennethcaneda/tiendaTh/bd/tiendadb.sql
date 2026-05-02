DROP DATABASE IF EXISTS tiendaEj_in5bm;
CREATE DATABASE tiendadb_in5bm;
USE tiendadb_in5bm;

CREATE TABLE clientes(
    dpi_cliente     BIGINT       PRIMARY KEY NOT NULL,
    nombre_cliente  VARCHAR(60)  NOT NULL,
    apellido_cliente VARCHAR(60) NOT NULL,
    direccion       VARCHAR(100) NOT NULL,
    estado          BOOLEAN      NOT NULL
);

-- Tabla: personal farmacéutico (usuarios)
CREATE TABLE usuarios(
    codigo_usuario INT         PRIMARY KEY NOT NULL AUTO_INCREMENT,
    username       VARCHAR(45) NOT NULL,
    password       VARCHAR(60) NOT NULL,
    email          VARCHAR(60) NOT NULL,
    rol            VARCHAR(45) NOT NULL,
    estado         BOOLEAN     NOT NULL
);

-- Tabla: despachos de medicamentos (ventas)
CREATE TABLE ventas(
    codigo_venta            INT            PRIMARY KEY NOT NULL AUTO_INCREMENT,
    fecha_venta             DATE           NOT NULL,
    total                   DECIMAL(10,2)  NOT NULL,
    estado                  BOOLEAN        NOT NULL,
    clientes_dpi_cliente    BIGINT         NOT NULL,
    CONSTRAINT fk_ventas_clientes
        FOREIGN KEY(clientes_dpi_cliente)
        REFERENCES clientes(dpi_cliente)
        ON UPDATE CASCADE ON DELETE CASCADE,
    usuarios_codigo_usuario INT            NOT NULL,
    CONSTRAINT fk_usuarios_ventas
        FOREIGN KEY(usuarios_codigo_usuario)
        REFERENCES usuarios(codigo_usuario)
        ON UPDATE CASCADE ON DELETE CASCADE
);


CREATE TABLE productos(
    codigo_producto INT           PRIMARY KEY AUTO_INCREMENT NOT NULL,
    nombre_producto VARCHAR(60)   NOT NULL,
    precio          DECIMAL(10,2) NOT NULL,
    stock           INT           NOT NULL,
    estado          BOOLEAN       NOT NULL
);

CREATE TABLE detalleventa(
    codigo_detalle_venta     INT            PRIMARY KEY NOT NULL AUTO_INCREMENT,
    cantidad                 INT            NOT NULL,
    precio_unitario          DECIMAL(10,2)  NOT NULL,
    subtotal                 DECIMAL(10,2)  NOT NULL,
    productos_codigo_producto INT            NOT NULL,
    CONSTRAINT fk_productos_dventas
        FOREIGN KEY(productos_codigo_producto)
        REFERENCES productos(codigo_producto)
        ON UPDATE CASCADE ON DELETE CASCADE,
    ventas_codigo_venta INT NOT NULL,
    CONSTRAINT fk_ventas_dventas
        FOREIGN KEY(ventas_codigo_venta)
        REFERENCES ventas(codigo_venta)
        ON UPDATE CASCADE ON DELETE CASCADE
);
