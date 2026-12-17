-- Limpieza de la tabla de prueba retirada en la etapa previa del proyecto ATAT.
-- Aplicar SOLO si la base de datos ya fue creada con la tabla de pruebas.
-- En H2 en modo archivo se puede aplicar desde la consola H2:
--   RUNSCRIPT FROM 'db/limpieza-datos-prueba.sql';
-- No afecta datos reales: la tabla solo contenia los datos de prueba iniciales.

DROP TABLE IF EXISTS mascotas;
