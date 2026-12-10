INSERT INTO tipo_indice (nombre, periodicidad, activo, descripcion)
VALUES ('ICL', 'DIARIA', TRUE, 'Indice para Contratos de Locacion (BCRA)');

INSERT INTO tipo_indice (nombre, periodicidad, activo, descripcion)
VALUES ('IPC', 'MENSUAL', TRUE, 'Indice de Precios al Consumidor (INDEC)');

INSERT INTO tipo_indice (nombre, periodicidad, activo, descripcion)
VALUES ('CVS', 'MENSUAL', TRUE, 'Coeficiente de Variacion Salarial (INDEC)');

INSERT INTO tipo_indice (nombre, periodicidad, activo, descripcion)
VALUES ('Casa Propia', 'MENSUAL', FALSE, 'Coeficiente Casa Propia (en desuso)');

-- valores por defecto, pueden ser modificados por el administrador del sistema
INSERT INTO configuracion_inmobiliaria (id, comision_por_defecto, interes_mora_diario_por_defecto)
VALUES (1, 10.0000, 0.1000);