-- Datos de ejemplo. Hibernate ejecuta este archivo después de crear las tablas.
-- S9: primero las categorías, porque cada producto apunta a una (categoria_id).
INSERT INTO categorias (nombre, descripcion) VALUES ('Abarrotes', 'Arroz, azúcar, aceite y otros básicos');
INSERT INTO categorias (nombre, descripcion) VALUES ('Bebidas', 'Agua, gaseosas y jugos');
INSERT INTO categorias (nombre, descripcion) VALUES ('Lácteos', 'Leche, yogur y quesos');
INSERT INTO categorias (nombre, descripcion) VALUES ('Limpieza', 'Detergentes y desinfectantes');
INSERT INTO categorias (nombre, descripcion) VALUES ('Snacks', 'Galletas y bocaditos (todavía sin productos)');
INSERT INTO productos (codigo, nombre, descripcion, precio, stock, activo, creado, categoria_id) VALUES ('ABR-001', 'Arroz superior 5 kg', 'Arroz extra de grano largo', 24.90, 18, TRUE, '2027-03-01', 1);
INSERT INTO productos (codigo, nombre, descripcion, precio, stock, activo, creado, categoria_id) VALUES ('ABR-002', 'Azúcar rubia 1 kg', 'Azúcar rubia doméstica', 4.20, 40, TRUE, '2027-03-01', 1);
INSERT INTO productos (codigo, nombre, descripcion, precio, stock, activo, creado, categoria_id) VALUES ('ABR-003', 'Aceite vegetal 1 L', 'Aceite de soya', 9.50, 4, TRUE, '2027-03-02', 1);
INSERT INTO productos (codigo, nombre, descripcion, precio, stock, activo, creado, categoria_id) VALUES ('BEB-001', 'Agua mineral 625 ml', 'Agua sin gas', 1.80, 60, TRUE, '2027-03-02', 2);
INSERT INTO productos (codigo, nombre, descripcion, precio, stock, activo, creado, categoria_id) VALUES ('BEB-002', 'Gaseosa 1.5 L', 'Bebida gasificada', 6.50, 0, FALSE, '2027-03-03', 2);
INSERT INTO productos (codigo, nombre, descripcion, precio, stock, activo, creado, categoria_id) VALUES ('LAC-001', 'Leche evaporada 400 g', 'Leche evaporada entera', 4.30, 36, TRUE, '2027-03-03', 3);
INSERT INTO productos (codigo, nombre, descripcion, precio, stock, activo, creado, categoria_id) VALUES ('LAC-002', 'Yogur de fresa 1 L', 'Yogur bebible', 7.90, 3, TRUE, '2027-03-04', 3);
INSERT INTO productos (codigo, nombre, descripcion, precio, stock, activo, creado, categoria_id) VALUES ('LIM-001', 'Detergente 900 g', 'Detergente en polvo', 11.40, 15, TRUE, '2027-03-04', 4);
