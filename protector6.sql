-- phpMyAdmin SQL Dump
-- version 5.2.0
-- https://www.phpmyadmin.net/
--
-- Servidor: 127.0.0.1
-- Tiempo de generación: 26-11-2024 a las 16:14:43
-- Versión del servidor: 10.4.25-MariaDB
-- Versión de PHP: 8.1.10

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de datos: `proyector6`
--
CREATE DATABASE IF NOT EXISTS `proyector6` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE `proyector6`;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `arma`
--

CREATE TABLE `arma` (
  `Nombre` varchar(30) NOT NULL,
  `Tipo` varchar(30) NOT NULL,
  `Destruccion` varchar(50) NOT NULL,
  `Control` varchar(30) NOT NULL,
  `Daño` int(11) NOT NULL,
  `Municion` int(11) NOT NULL,
  `CapacidadMaxima` int(11) NOT NULL,
  `Cadencia` int(11) NOT NULL,
  `VelocidadRecarga` double NOT NULL,
  `TiempoApuntado` double NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Volcado de datos para la tabla `arma`
--

INSERT INTO `arma` (`Nombre`, `Tipo`, `Destruccion`, `Control`, `Daño`, `Municion`, `CapacidadMaxima`, `Cadencia`, `VelocidadRecarga`, `TiempoApuntado`) VALUES
('ARX200', 'Fusil de asalto', 'Medio Bajo', 'Bajo', 41, 20, 181, 700, 3.4, 0.47),
('556XI', 'Fusil de asalto', 'Bajo', 'Bajo', 47, 30, 181, 980, 2.96, 0.47),
('C7E', 'Fusil de asalto', 'Bajo', 'Bajo', 42, 30, 176, 800, 2.8, 0.47),
('TYPE-89', 'Fusil de asalto', 'Bajo', 'Medio bajo', 40, 20, 181, 850, 3.3, 0.47),
('V308', 'Fusil de asalto', 'Medio', 'Bajo', 44, 50, 201, 700, 3.3, 0.47),
('9MM-C1', 'Subfusil', 'Bajo', 'Bajo', 40, 34, 171, 575, 2.7, 0.41),
('M590A1', 'Escopeta', 'Completa', 'Bajo', 48, 7, 50, 220, 1.6, 0.29),
('MP5', 'Subfusil', 'Bajo', 'Medio bajo', 30, 30, 181, 800, 2.9, 0.41);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `habilidad`
--

CREATE TABLE `habilidad` (
  `Nombre` varchar(50) NOT NULL,
  `Descripcion` varchar(100) NOT NULL,
  `CantidadUsos` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Volcado de datos para la tabla `habilidad`
--

INSERT INTO `habilidad` (`Nombre`, `Descripcion`, `CantidadUsos`) VALUES
('Hola', 'Caca', 2),
('H', 'h', 1),
('Holaa', 'Hola mundo', 1),
('CARGA EXOTERMICA', 'Coloca una carga de reaccion exotermica que destruye paredes fortificadas.', 2),
('EYENOX MODELO III', 'Visor de rastreo, que localiza al enemigo al revelar e indentificar pisadas recientes', 3),
('X-KAIROS', 'Lanzador de granadas de 40MM que dispara proyectiles explosivos que se detonan de forma remota', 18),
('FELPUDO TRAMPA', 'Oculta una trampa que incapacita a cualquier enemigo', 3),
('INIBIDOR DE SEÑAL', 'Inhibidor que hace que los dispositivos electronicos a su alcance fallen', 4),
('PISTOLA HIPODERMICA', 'Inyeccion que proporciona a Doc y su equipo una mejora de salud, o que reanima a agentes a distancia', 3);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `usuario`
--

CREATE TABLE `usuario` (
  `Apodo` varchar(30) NOT NULL,
  `Nombre` varchar(30) NOT NULL,
  `Escuadron` varchar(50) NOT NULL,
  `Organizacion` varchar(50) NOT NULL,
  `Nacionalidad` varchar(50) NOT NULL,
  `Categoria` varchar(20) NOT NULL,
  `Edad` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Volcado de datos para la tabla `usuario`
--

INSERT INTO `usuario` (`Apodo`, `Nombre`, `Escuadron`, `Organizacion`, `Nacionalidad`, `Categoria`, `Edad`) VALUES
('JACKAL', 'Ryad Ramírez Al-Hassar', 'Viperstrike', 'GEO', 'Español', 'Atacante', 48),
('HIBANA', 'Yumiko Imgawa', 'WolfGuard', 'SAT', 'Japones', 'Atacante', 39),
('FROST', 'Tina Lin Tsang', 'Wolfguard', 'JTF2', 'Canadiense', 'Defensor', 31),
('MUTE', 'Mark R. Charlar', 'ViperStriker', 'SAS', 'Britanico', 'Defensor', 25),
('DOC', 'Gustave Kateb', 'WolfWard', 'GIGN', 'Frances', 'Defensor', 39),
('THERMITE', 'Jordan Trace', 'RedHammer', 'FBI', 'Estadounidense', 'Atacante', 35);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
