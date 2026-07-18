
CREATE TABLE alumnos (
    NL              INT AUTO_INCREMENT PRIMARY KEY,
    nombres         VARCHAR(100) NOT NULL,
    apellidoP       VARCHAR(100) NOT NULL,
    apellidoM       VARCHAR(100) NOT NULL,
    correo          VARCHAR(150) NOT NULL UNIQUE
) ENGINE=InnoDB
  DEFAULT CHARSET=utf8mb4
  COLLATE=utf8mb4_general_ci;


CREATE TABLE materias (
    id              INT AUTO_INCREMENT PRIMARY KEY,
    nombre_materia  VARCHAR(150) NOT NULL
) ENGINE=InnoDB
  DEFAULT CHARSET=utf8mb4
  COLLATE=utf8mb4_general_ci;


CREATE TABLE usuarios (
    id_usuario              INT AUTO_INCREMENT PRIMARY KEY,
    nombres                 VARCHAR(100) DEFAULT NULL,
    apellidoP               VARCHAR(100) DEFAULT NULL,
    apellidoM               VARCHAR(100) DEFAULT NULL,
    correo                  VARCHAR(150) NOT NULL UNIQUE,
    contrasena              VARCHAR(255) NOT NULL,
    rol                     ENUM('Docente','Alumno') NOT NULL,
    codigo_verificacion     VARCHAR(6) DEFAULT NULL,
    expiracion_codigo       DATETIME DEFAULT NULL,
    correo_verificado       BOOLEAN NOT NULL DEFAULT FALSE,
    fecha_creacion          TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    nl_alumno               INT DEFAULT NULL,

    CONSTRAINT fk_usuarios_nl_alumno
        FOREIGN KEY (nl_alumno)
        REFERENCES alumnos(NL)
) ENGINE=InnoDB
  DEFAULT CHARSET=utf8mb4
  COLLATE=utf8mb4_general_ci;


CREATE TABLE calificaciones (
    NL_alumno          INT NOT NULL,
    id_materia         INT NOT NULL,
    p1                 DECIMAL(4,1) DEFAULT NULL,
    p2                 DECIMAL(4,1) DEFAULT NULL,
    p3                 DECIMAL(4,1) DEFAULT NULL,
    promedio_final     DECIMAL(4,1) DEFAULT NULL,

    PRIMARY KEY (NL_alumno, id_materia),

    CONSTRAINT fk_calificaciones_alumno
        FOREIGN KEY (NL_alumno)
        REFERENCES alumnos(NL),

    CONSTRAINT fk_calificaciones_materia
        FOREIGN KEY (id_materia)
        REFERENCES materias(id)
) ENGINE=InnoDB
  DEFAULT CHARSET=utf8mb4
  COLLATE=utf8mb4_general_ci;


INSERT INTO alumnos (NL, nombres, apellidoP, apellidoM, correo) VALUES
(1, 'Paola Yareni', 'Calixto', 'Bello', '57231900086_i@utrng.edu.mx'),
(2, 'Mario', 'Cuevas', 'García', '57231900067_i@utrng.edu.mx'),
(3, 'Marco Antonio', 'De Aquino', 'Vargas', '572319000108_i@utrng.edu.mx'),
(4, 'Emmauel', 'Flores', 'Esteban', '57231900069_i@utrng.edu.mx'),
(5, 'Vicente Tadeo', 'Gabriel', 'González', '57231900070_i@utrng.edu.mx'),
(6, 'Isaí', 'Gutiérrez', 'Zamudio', '57231900072_i@utrng.edu.mx'),
(7, 'Victor', 'Jaimes', 'Vázques', '57231900075_i@utrng.edu.mx'),
(8, 'Rosalinda', 'Moreno', 'Hernández', '57231900076_i@utrng.edu.mx'),
(9, 'Deyanira', 'Pascualeño', 'Tlacotempa', '57231900095_i@utrng.edu.mx'),
(10, 'Junior Gerardo', 'Ramírez', 'Galindo', '57191900150_i@utrng.edu.mx'),
(11, 'Axel Uriel', 'Ramos', 'López', '57231900096_i@utrng.edu.mx'),
(12, 'Alma Delia', 'Sánchez', 'Juárez', '57231900099_i@utrng.edu.mx'),
(13, 'Francisco Javier', 'Silverio', 'Cuesta', '572319000101_i@utrng.edu.mx'),
(14, 'Jessica Edith', 'Toriro', 'Casarrubias', '572319000102_i@utrng.edu.mx'),
(15, 'Iris Gabriel', 'Torres', 'Díaz', '57231900081_i@utrng.edu.mx'),
(16, 'Alex Jvier', 'Santos', 'Nava', '57231900100_i@utrng.edu.mx'),
(17, 'Axel Andrés', 'Trinidad', 'Jiménes', '57231900104_i@utrng.edu.mx');


INSERT INTO materias (id, nombre_materia) VALUES
(1, 'Desarrollo para Dispositivos Inteligentes'),
(2, 'Desarrollo Web Integral');


INSERT INTO usuarios
(id_usuario, nombres, apellidoP, apellidoM, correo, contrasena, rol,
 codigo_verificacion, expiracion_codigo, correo_verificado, fecha_creacion, nl_alumno)
VALUES
(1, 'Vicente Tadeo', 'Gabriel', 'González', 'vtadeo361@gmail.com',
'jD+elyfMPwIzJ5Dh8fcx6A==:fbtI96RYnIPDBiqvXMASRb+4XqhKLLyHdyGPjRUQwxc=',
'Docente', NULL, '2026-07-16 19:00:18', TRUE, '2026-07-17 00:58:18', NULL),

(2, NULL, NULL, NULL, '57231900070_i@utrng.edu.mx',
'jx+W9ENM2mLF+YyWa3D9Zw==:Pf3J6OUFPDjr9mOoC0sXZSvcnkvCjizkTgMJBxl2tsA=',
'Alumno', NULL, '2026-07-16 19:47:10', TRUE, '2026-07-17 01:45:10', 5),

(3, NULL, NULL, NULL, '57231900076_i@utrng.edu.mx',
'qTM8V2Ddb8+OF8BDX2eh/g==:ob7NTJzs0/8jVZCrbmd++ZTkBWuVZCilDV9YP1U5sZA=',
'Alumno', NULL, '2026-07-16 19:51:47', TRUE, '2026-07-17 01:49:47', 8),

(4, NULL, NULL, NULL, '57231900069_i@utrng.edu.mx',
'SJxgwh6jiZWRfM5i+QwsMA==:kMlP0qMeNZdH34YEKO7/Xuo1WNQikkHSNWRRIssouxo=',
'Alumno', NULL, '2026-07-16 19:55:07', TRUE, '2026-07-17 01:53:07', 4),

(5, NULL, NULL, NULL, '572319000108_i@utrng.edu.mx',
'8iJcStyQCFFy7uB1So8Fgg==:71fVQE3N5GocJ13nI0Qs6bCEsOYvuN4pWnuK2gjiz7w=',
'Alumno', '672522', '2026-07-17 22:21:36', FALSE, '2026-07-18 04:02:24', 3);


INSERT INTO calificaciones
(NL_alumno, id_materia, p1, p2, p3, promedio_final)
VALUES
(4, 1, 8.0, NULL, NULL, 8.0),
(4, 2, 10.0, NULL, NULL, 10.0),
(5, 1, 9.0, NULL, NULL, 9.0),
(5, 2, 10.0, NULL, NULL, 10.0),
(8, 1, 10.0, NULL, NULL, 10.0),
(8, 2, 8.0, NULL, NULL, 8.0);