DROP DATABASE IF EXISTS clase_marcial;
CREATE DATABASE clase_marcial CHARACTER SET utf8mb4 COLLATE utf8mb4_spanish_ci;
USE clase_marcial;

CREATE TABLE tipo_clase (
    id_tipo INT PRIMARY KEY NOT NULL,
    nombre_tipoclase VARCHAR(20) NOT NULL,

    CONSTRAINT un_tipo_clase_nombre_tipoclase UNIQUE (nombre_tipoclase)
);

CREATE TABLE estudiante (
    id_estudiante INT PRIMARY KEY NOT NULL AUTO_INCREMENT,
    rut VARCHAR(12) NOT NULL,
    nombre VARCHAR(20) NOT NULL,
    apellido VARCHAR(20) NOT NULL,
    edad INT NOT NULL,
    cinturon VARCHAR(20 )NOT NULL,
    experiencia INT NOT NULL,

    CONSTRAINT CHK_CINTURON
    CHECK (cinturon IN ('blanco','rojo','negro')),
    CONSTRAINT CHK_EDAD
    CHECK (edad BETWEEN 20 AND 25),
    CONSTRAINT CHK_EXPERIENCIA
    CHECK (experiencia >= 0)
);

CREATE TABLE clase (
    id_clase INT PRIMARY KEY NOT NULL AUTO_INCREMENT,
    id_tipo INT NOT NULL,
    codigo VARCHAR(5) NOT NULL,
    duracion_meses INT NOT NULL,
    meses_cursados INT NOT NULL DEFAULT 0,
    arte_marcial VARCHAR(50) NOT NULL,
    estado VARCHAR(20) NOT NULL,

    prueba_ingreso BOOLEAN,
    sala_privada BOOLEAN,

    duracion_sparring INT,
    numero_integrantes INT,

    id_estudiante INT NOT NULL,


    CONSTRAINT FK_CLASE_ESTUDIANTE FOREIGN KEY (id_estudiante) REFERENCES estudiante(id_estudiante),
    CONSTRAINT FK_CLASE_TIPO_CLASE FOREIGN KEY (id_tipo) REFERENCES tipo_clase(id_tipo),

    CONSTRAINT CHK_DURACION_MESES
    CHECK (duracion_meses BETWEEN 2 AND 6),
    CONSTRAINT CHK_MESES_CURSADOS
    CHECK (meses_cursados BETWEEN 0 AND 6)
    );

    INSERT INTO tipo_clase (id_tipo, nombre_tipoclase) VALUES (1, 'Clase Individual');
    INSERT INTO tipo_clase (id_tipo, nombre_tipoclase) VALUES (2, 'Clase Grupal');
