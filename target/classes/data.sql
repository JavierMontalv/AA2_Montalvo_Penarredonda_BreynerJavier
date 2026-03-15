-- src/main/resources/data.sql
INSERT INTO categorias (nombre, descripcion, activo)
SELECT 'Tablets', 'Tablets para estudio y trabajo', 1
WHERE NOT EXISTS (
  SELECT 1 FROM categorias WHERE nombre = 'Tablets'
);

INSERT INTO productos (nombre, descripcion, precio, stock, imagen_url, activo, categoria_id)
SELECT 'Tablet Samsung Galaxy Tab', 'Tablet de alto desempeño', 1800000.00, 10, 'https://example.com/tablet.jpg', 1, 1
WHERE NOT EXISTS (
  SELECT 1 FROM productos WHERE nombre = 'Tablet Samsung Galaxy Tab'
);
