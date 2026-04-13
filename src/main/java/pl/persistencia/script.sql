DROP DATABASE IF EXISTS usuarios_db;
CREATE DATABASE usuarios_db; USE usuarios_db;

CREATE TABLE usuario (
	Identificacion VARCHAR(20) PRIMARY KEY,
	Nombres VARCHAR(50) NOT NULL,
	Apellidos VARCHAR(50) NOT NULL,
	indiceSexo TINYINT NOT NULL,
	textoSexo VARCHAR(20) NOT NULL,
	Contrasenya VARCHAR(20) NOT NULL,
);

