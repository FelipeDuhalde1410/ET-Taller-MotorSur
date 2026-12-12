CREATE DATABASE IF NOT EXISTS motorsur_taller
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_spanish_ci;

USE motorsur_taller;

-- Catálogo de tipos de vehículo
CREATE TABLE IF NOT EXISTS tipo_vehiculo (
                                             id_tipo INT NOT NULL,
                                             descripcion VARCHAR(30) NOT NULL,

    CONSTRAINT pk_tipo_vehiculo PRIMARY KEY (id_tipo),
    CONSTRAINT uq_tipo_vehiculo_descripcion UNIQUE (descripcion)
    );

-- Propietarios
CREATE TABLE IF NOT EXISTS propietario (
                                           rut VARCHAR(20) NOT NULL,
    nombre_completo VARCHAR(150) NOT NULL,
    telefono CHAR(9) NOT NULL,

    CONSTRAINT pk_propietario PRIMARY KEY (rut),
    CONSTRAINT ck_propietario_telefono
    CHECK (telefono REGEXP '^[0-9]{9}$')
    );

-- Vehículos.
-- Los campos que no corresponden al tipo quedan en NULL.
CREATE TABLE IF NOT EXISTS vehiculo (
                                        patente VARCHAR(6) NOT NULL,
    id_tipo INT NOT NULL,
    rut_propietario VARCHAR(20) NOT NULL,

    marca VARCHAR(80) NOT NULL,
    modelo VARCHAR(80) NOT NULL,
    ano_fabricacion INT NOT NULL,
    kilometraje INT NOT NULL,
    estado VARCHAR(20) NOT NULL DEFAULT 'Recibido',

    -- Datos del automóvil
    cantidad_puertas INT NULL,
    combustible VARCHAR(20) NULL,

    -- Datos de la motocicleta
    cilindrada INT NULL,
    tipo_uso VARCHAR(20) NULL,

    -- Datos del camión
    capacidad_carga DECIMAL(5,2) NULL,
    cantidad_ejes INT NULL,

    CONSTRAINT pk_vehiculo PRIMARY KEY (patente),

    CONSTRAINT fk_vehiculo_tipo
    FOREIGN KEY (id_tipo) REFERENCES tipo_vehiculo(id_tipo),

    CONSTRAINT fk_vehiculo_propietario
    FOREIGN KEY (rut_propietario) REFERENCES propietario(rut),

    CONSTRAINT ck_vehiculo_ano
    CHECK (ano_fabricacion >= 1980),

    CONSTRAINT ck_vehiculo_kilometraje
    CHECK (kilometraje >= 0),

    CONSTRAINT ck_vehiculo_estado
    CHECK (estado IN ('Recibido', 'En reparación', 'Listo', 'Entregado')),

    CONSTRAINT ck_vehiculo_datos_tipo CHECK (
    (
                                                id_tipo = 1
                                                AND patente REGEXP '^([A-Z]{4}[0-9]{2}|[A-Z]{2}[0-9]{4})$'
                                                AND cantidad_puertas IS NOT NULL
                                                AND cantidad_puertas BETWEEN 2 AND 5
                                                AND combustible IS NOT NULL
                                                AND combustible IN ('Bencina', 'Diésel', 'Eléctrico')
    AND cilindrada IS NULL AND tipo_uso IS NULL
    AND capacidad_carga IS NULL AND cantidad_ejes IS NULL
    )
    OR
(
    id_tipo = 2
    AND patente REGEXP '^[A-Z]{3}[0-9]{2}$'
    AND cilindrada IS NOT NULL
    AND cilindrada BETWEEN 50 AND 2000
    AND tipo_uso IS NOT NULL
    AND tipo_uso IN ('Urbana', 'Deportiva', 'TodoTerreno')
    AND cantidad_puertas IS NULL AND combustible IS NULL
    AND capacidad_carga IS NULL AND cantidad_ejes IS NULL
    )
    OR
(
    id_tipo = 3
    AND patente REGEXP '^([A-Z]{4}[0-9]{2}|[A-Z]{2}[0-9]{4})$'
    AND capacidad_carga IS NOT NULL
    AND capacidad_carga > 0 AND capacidad_carga <= 45
    AND cantidad_ejes IS NOT NULL
    AND cantidad_ejes BETWEEN 2 AND 9
    AND cantidad_puertas IS NULL AND combustible IS NULL
    AND cilindrada IS NULL AND tipo_uso IS NULL
)
    )
    );

-- Tipos iniciales. INSERT IGNORE permite volver a ejecutar el script.
INSERT IGNORE INTO tipo_vehiculo (id_tipo, descripcion)
VALUES
    (1, 'Automóvil'),
    (2, 'Motocicleta'),
    (3, 'Camión');

-- Comprobación
SHOW TABLES;
SELECT * FROM tipo_vehiculo;