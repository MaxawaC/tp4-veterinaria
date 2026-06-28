-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Servidor: 127.0.0.1:3307
-- Tiempo de generación: 28-06-2026 a las 15:31:50
-- Versión del servidor: 10.4.32-MariaDB
-- Versión de PHP: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de datos: `veterinaria`
--

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `historial_clinico`
--

CREATE TABLE `historial_clinico` (
  `id_historial` int(11) NOT NULL,
  `fecha_consulta` date NOT NULL,
  `diagnostico` text NOT NULL,
  `tratamiento` text DEFAULT NULL,
  `observaciones` text DEFAULT NULL,
  `id_mascota` int(11) NOT NULL,
  `id_veterinario` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `historial_clinico`
--

INSERT INTO `historial_clinico` (`id_historial`, `fecha_consulta`, `diagnostico`, `tratamiento`, `observaciones`, `id_mascota`, `id_veterinario`) VALUES
(1, '2026-05-10', 'Infeccion estomacal', 'Antibioticos durante 5 dias', 'Paciente estable', 1, 1),
(2, '2026-05-11', 'Vacunacion anual aplicada', 'Ninguno', 'Control normal', 2, 1),
(3, '2026-05-11', 'Parasitos intestinales', 'Desparasitacion', 'Debe regresar en 30 dias', 3, 1),
(4, '2026-05-12', 'Fractura leve', 'Reposo y medicacion', 'Seguimiento semanal', 5, 1),
(5, '2026-05-12', 'Dermatitis alergica', 'Crema dermatologica', 'Evitar ciertos alimentos', 8, 1);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `inventario`
--

CREATE TABLE `inventario` (
  `id_producto` int(11) NOT NULL,
  `nombre_producto` varchar(100) NOT NULL,
  `categoria` varchar(50) DEFAULT NULL,
  `cantidad` int(11) NOT NULL,
  `precio` decimal(10,2) DEFAULT NULL,
  `fecha_vencimiento` date DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `inventario`
--

INSERT INTO `inventario` (`id_producto`, `nombre_producto`, `categoria`, `cantidad`, `precio`, `fecha_vencimiento`) VALUES
(1, 'Vacuna Antirrabica', 'Vacunas', 25, 15000.00, '2027-01-10'),
(2, 'Antibiotico Veterinario', 'Medicamentos', 18, 8500.00, '2026-11-20'),
(3, 'Desparasitante', 'Medicamentos', 30, 6500.00, '2027-03-15'),
(4, 'Jeringas', 'Insumos', 100, 500.00, '2028-06-10'),
(5, 'Guantes Latex', 'Insumos', 200, 250.00, '2027-08-01'),
(6, 'Vitaminas Caninas', 'Suplementos', 15, 7200.00, '2026-12-05'),
(7, 'Shampoo Medicinal', 'Higiene', 10, 5400.00, '2027-05-12');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `mascota`
--

CREATE TABLE `mascota` (
  `id_mascota` int(11) NOT NULL,
  `nombre` varchar(50) NOT NULL,
  `especie` varchar(50) NOT NULL,
  `raza` varchar(50) DEFAULT NULL,
  `edad` int(11) DEFAULT NULL,
  `peso` decimal(5,2) DEFAULT NULL,
  `sexo` varchar(20) DEFAULT NULL,
  `color` varchar(30) DEFAULT NULL,
  `id_propietario` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `mascota`
--

INSERT INTO `mascota` (`id_mascota`, `nombre`, `especie`, `raza`, `edad`, `peso`, `sexo`, `color`, `id_propietario`) VALUES
(1, 'Luna', 'Perro', 'Labrador', 4, 22.50, 'Hembra', 'Dorado', 1),
(2, 'Rocky', 'Perro', 'Bulldog', 3, 18.20, 'Macho', 'Blanco', 2),
(3, 'Nina', 'Gato', 'Siames', 2, 4.30, 'Hembra', 'Crema', 1),
(4, 'Max', 'Perro', 'Caniche', 5, 8.70, 'Macho', 'Negro', 3),
(5, 'Toby', 'Perro', 'Pastor Aleman', 6, 30.40, 'Macho', 'Marron', 4),
(6, 'Milo', 'Gato', 'Persa', 1, 3.90, 'Macho', 'Gris', 5),
(7, 'Kira', 'Perro', 'Golden Retriever', 2, 24.60, 'Hembra', 'Dorado', 6),
(8, 'Simba', 'Gato', 'Comun', 3, 5.10, 'Macho', 'Naranja', 7);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `propietario`
--

CREATE TABLE `propietario` (
  `id_propietario` int(11) NOT NULL,
  `nombre` varchar(50) NOT NULL,
  `apellido` varchar(50) NOT NULL,
  `telefono` varchar(20) DEFAULT NULL,
  `direccion` varchar(100) DEFAULT NULL,
  `email` varchar(100) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `propietario`
--

INSERT INTO `propietario` (`id_propietario`, `nombre`, `apellido`, `telefono`, `direccion`, `email`) VALUES
(1, 'Juan', 'Perez', '3884123456', 'Av. Belgrano 120', 'juan@gmail.com'),
(2, 'Maria', 'Lopez', '3884556677', 'San Martin 456', 'maria@gmail.com'),
(3, 'Carlos', 'Gomez', '3884998877', 'Lavalle 890', 'carlos@gmail.com'),
(4, 'Lucia', 'Fernandez', '3884777444', 'Alvear 123', 'lucia@gmail.com'),
(5, 'Martin', 'Sosa', '3884666888', 'Patricias Argentinas 540', 'martin@gmail.com'),
(6, 'Ana', 'Ruiz', '3884333555', 'Mitre 250', 'ana@gmail.com'),
(7, 'Fernando', 'Diaz', '3884888999', 'Necochea 741', 'fernando@gmail.com');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `turno`
--

CREATE TABLE `turno` (
  `id_turno` int(11) NOT NULL,
  `fecha` date NOT NULL,
  `hora` time NOT NULL,
  `motivo_consulta` varchar(200) DEFAULT NULL,
  `estado` varchar(30) DEFAULT NULL,
  `id_mascota` int(11) NOT NULL,
  `id_veterinario` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `turnos_java`
--

CREATE TABLE `turnos_java` (
  `id_turno` int(11) NOT NULL,
  `mascota` varchar(50) DEFAULT NULL,
  `propietario` varchar(50) DEFAULT NULL,
  `fecha` varchar(20) DEFAULT NULL,
  `hora` varchar(20) DEFAULT NULL,
  `veterinario` varchar(50) DEFAULT NULL,
  `motivo` varchar(100) DEFAULT NULL,
  `estado` varchar(30) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `turnos_java`
--

INSERT INTO `turnos_java` (`id_turno`, `mascota`, `propietario`, `fecha`, `hora`, `veterinario`, `motivo`, `estado`) VALUES
(1, 'Blacky', 'Roberto Gomez', '18/03/2026', '18:30', 'Dr. Fernando Pérez', 'Control general', 'Confirmado'),
(2, 'Lulu', 'Maria Fernandez', '02/05/2026', '11:45', 'Dr. Fernando Pérez', 'Infeccion estomacal', 'Programado'),
(3, 'Uma', 'Francisca Ramirez', '22/05/2026', '20:00', 'Dr. Fernando Pérez', 'Vacunacion', 'Finalizado'),
(4, 'Maia', 'Carlos Rodiguez', '26/05/2026', '18:30', 'Dr. Fernando Pérez', 'Infeccion', 'Cancelado'),
(7, 'Moro', 'Santiago Gimenez', '15/06/2026', '18:00', 'Dr. Fernando Pérez', 'Control', 'Cancelado');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `veterinario`
--

CREATE TABLE `veterinario` (
  `id_veterinario` int(11) NOT NULL,
  `nombre` varchar(50) NOT NULL,
  `apellido` varchar(50) NOT NULL,
  `especialidad` varchar(100) DEFAULT NULL,
  `telefono` varchar(20) DEFAULT NULL,
  `email` varchar(100) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `veterinario`
--

INSERT INTO `veterinario` (`id_veterinario`, `nombre`, `apellido`, `especialidad`, `telefono`, `email`) VALUES
(1, 'Fernando', 'Perez', 'Clinica General', '3884111222', 'fperez@veterinaria.com');

--
-- Índices para tablas volcadas
--

--
-- Indices de la tabla `historial_clinico`
--
ALTER TABLE `historial_clinico`
  ADD PRIMARY KEY (`id_historial`),
  ADD KEY `id_mascota` (`id_mascota`),
  ADD KEY `id_veterinario` (`id_veterinario`);

--
-- Indices de la tabla `inventario`
--
ALTER TABLE `inventario`
  ADD PRIMARY KEY (`id_producto`);

--
-- Indices de la tabla `mascota`
--
ALTER TABLE `mascota`
  ADD PRIMARY KEY (`id_mascota`),
  ADD KEY `id_propietario` (`id_propietario`);

--
-- Indices de la tabla `propietario`
--
ALTER TABLE `propietario`
  ADD PRIMARY KEY (`id_propietario`);

--
-- Indices de la tabla `turno`
--
ALTER TABLE `turno`
  ADD PRIMARY KEY (`id_turno`),
  ADD KEY `id_mascota` (`id_mascota`),
  ADD KEY `id_veterinario` (`id_veterinario`);

--
-- Indices de la tabla `turnos_java`
--
ALTER TABLE `turnos_java`
  ADD PRIMARY KEY (`id_turno`);

--
-- Indices de la tabla `veterinario`
--
ALTER TABLE `veterinario`
  ADD PRIMARY KEY (`id_veterinario`);

--
-- AUTO_INCREMENT de las tablas volcadas
--

--
-- AUTO_INCREMENT de la tabla `historial_clinico`
--
ALTER TABLE `historial_clinico`
  MODIFY `id_historial` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT de la tabla `inventario`
--
ALTER TABLE `inventario`
  MODIFY `id_producto` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=8;

--
-- AUTO_INCREMENT de la tabla `mascota`
--
ALTER TABLE `mascota`
  MODIFY `id_mascota` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=9;

--
-- AUTO_INCREMENT de la tabla `propietario`
--
ALTER TABLE `propietario`
  MODIFY `id_propietario` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=8;

--
-- AUTO_INCREMENT de la tabla `turno`
--
ALTER TABLE `turno`
  MODIFY `id_turno` int(11) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT de la tabla `turnos_java`
--
ALTER TABLE `turnos_java`
  MODIFY `id_turno` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=8;

--
-- AUTO_INCREMENT de la tabla `veterinario`
--
ALTER TABLE `veterinario`
  MODIFY `id_veterinario` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=2;

--
-- Restricciones para tablas volcadas
--

--
-- Filtros para la tabla `historial_clinico`
--
ALTER TABLE `historial_clinico`
  ADD CONSTRAINT `historial_clinico_ibfk_1` FOREIGN KEY (`id_mascota`) REFERENCES `mascota` (`id_mascota`),
  ADD CONSTRAINT `historial_clinico_ibfk_2` FOREIGN KEY (`id_veterinario`) REFERENCES `veterinario` (`id_veterinario`);

--
-- Filtros para la tabla `mascota`
--
ALTER TABLE `mascota`
  ADD CONSTRAINT `mascota_ibfk_1` FOREIGN KEY (`id_propietario`) REFERENCES `propietario` (`id_propietario`);

--
-- Filtros para la tabla `turno`
--
ALTER TABLE `turno`
  ADD CONSTRAINT `turno_ibfk_1` FOREIGN KEY (`id_mascota`) REFERENCES `mascota` (`id_mascota`),
  ADD CONSTRAINT `turno_ibfk_2` FOREIGN KEY (`id_veterinario`) REFERENCES `veterinario` (`id_veterinario`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
