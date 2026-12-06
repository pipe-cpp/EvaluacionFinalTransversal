
DROP DATABASE IF EXISTS embotelladora_los_andes;
CREATE DATABASE embotelladora_los_andes
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

USE embotelladora_los_andes;

CREATE TABLE productos (
  codigo                VARCHAR(20)   NOT NULL,
  nombre                VARCHAR(100)  NOT NULL,
  precio_unitario       DECIMAL(10,2) NOT NULL,
  stock                 INT           NOT NULL DEFAULT 0,
  volumen_ml            INT           NOT NULL,
  tipo                  ENUM('CARBONATADA','NATURAL','AGUA') NOT NULL,

  nivel_gasificacion    DECIMAL(5,2)  NULL,
  sabor                 VARCHAR(50)   NULL,

  
  porcentaje_fruta      DECIMAL(5,2)  NULL,
  contiene_conservantes BOOLEAN       NULL,


  tipo_agua             VARCHAR(20)   NULL,
  origen                VARCHAR(100)  NULL,

  PRIMARY KEY (codigo),

  CONSTRAINT chk_precio_positivo CHECK (precio_unitario > 0),
  
  CONSTRAINT chk_stock_no_negativo CHECK (stock >= 0),
  
  CONSTRAINT chk_volumen_valido CHECK (volumen_ml IN (350, 500, 1000, 1500, 2000, 3000)),
  
  CONSTRAINT chk_tipo_agua CHECK (tipo_agua IS NULL OR tipo_agua IN ('purificada','mineral','saborizada')),
  
  CONSTRAINT chk_producto_tipo CHECK (
    (tipo = 'CARBONATADA'
       AND nivel_gasificacion IS NOT NULL AND sabor IS NOT NULL
       AND porcentaje_fruta IS NULL AND contiene_conservantes IS NULL
       AND tipo_agua IS NULL AND origen IS NULL)
    OR
    (tipo = 'NATURAL'
       AND porcentaje_fruta IS NOT NULL AND contiene_conservantes IS NOT NULL
       AND nivel_gasificacion IS NULL AND sabor IS NULL
       AND tipo_agua IS NULL AND origen IS NULL)
    OR
    (tipo = 'AGUA'
       AND tipo_agua IS NOT NULL AND origen IS NOT NULL
       AND nivel_gasificacion IS NULL AND sabor IS NULL
       AND porcentaje_fruta IS NULL AND contiene_conservantes IS NULL)
  )
) ENGINE=InnoDB;

CREATE TABLE clientes (
  rut       VARCHAR(12)  NOT NULL,
  nombre    VARCHAR(100) NOT NULL,
  direccion VARCHAR(200) NOT NULL,
  telefono  VARCHAR(20)  NOT NULL,
  PRIMARY KEY (rut)
) ENGINE=InnoDB;

CREATE TABLE despachos (
  numero_despacho VARCHAR(20) NOT NULL,
  fecha           DATE        NOT NULL,
  rut_cliente     VARCHAR(12) NOT NULL,
  estado          ENUM('PENDIENTE','CONFIRMADO','CANCELADO') NOT NULL DEFAULT 'PENDIENTE',
  PRIMARY KEY (numero_despacho),
  CONSTRAINT fk_despacho_cliente FOREIGN KEY (rut_cliente)
    REFERENCES clientes(rut) ON UPDATE CASCADE ON DELETE RESTRICT
) ENGINE=InnoDB;


CREATE TABLE detalle_despacho (
  id_detalle       INT           NOT NULL AUTO_INCREMENT,
  numero_despacho  VARCHAR(20)   NOT NULL,
  codigo_producto  VARCHAR(20)   NOT NULL,
  cantidad         INT           NOT NULL,
  precio_unitario  DECIMAL(10,2) NOT NULL,
  PRIMARY KEY (id_detalle),
  CONSTRAINT fk_detalle_despacho FOREIGN KEY (numero_despacho)
    REFERENCES despachos(numero_despacho) ON DELETE CASCADE,
  CONSTRAINT fk_detalle_producto FOREIGN KEY (codigo_producto)
    REFERENCES productos(codigo) ON UPDATE CASCADE ON DELETE RESTRICT,
  CONSTRAINT chk_cantidad_positiva CHECK (cantidad > 0),
  CONSTRAINT chk_precio_detalle_positivo CHECK (precio_unitario > 0)
) ENGINE=InnoDB;

INSERT INTO productos
  (codigo, nombre, precio_unitario, stock, volumen_ml, tipo, nivel_gasificacion, sabor, porcentaje_fruta, contiene_conservantes, tipo_agua, origen)
VALUES
  -- Bebidas carbonatadas
  ('B001','Cola Clásica 350 ml',     800.00, 1500,  350,'CARBONATADA', 2.50,'Cola',    NULL, NULL, NULL, NULL),
  ('B002','Cola Clásica 500 ml',    1100.00, 1200,  500,'CARBONATADA', 2.50,'Cola',    NULL, NULL, NULL, NULL),
  ('B003','Cola Clásica 1000 ml',   1800.00,  900, 1000,'CARBONATADA', 2.50,'Cola',    NULL, NULL, NULL, NULL),
  ('B004','Cola Clásica 2000 ml',   3200.00,  600, 2000,'CARBONATADA', 2.50,'Cola',    NULL, NULL, NULL, NULL),
  ('B005','Naranja 500 ml',         1000.00, 1000,  500,'CARBONATADA', 2.80,'Naranja', NULL, NULL, NULL, NULL),
  ('B006','Naranja 1500 ml',        2500.00,  700, 1500,'CARBONATADA', 2.80,'Naranja', NULL, NULL, NULL, NULL),
  ('B007','Limón 350 ml',            750.00,  800,  350,'CARBONATADA', 2.30,'Limón',   NULL, NULL, NULL, NULL),
  ('B008','Limón 1000 ml',          1700.00,  550, 1000,'CARBONATADA', 2.30,'Limón',   NULL, NULL, NULL, NULL),

  -- Bebidas naturales
  ('B009','Jugo de Manzana 500 ml',  1500.00, 400,  500,'NATURAL', NULL, NULL, 35.00, FALSE, NULL, NULL),
  ('B010','Jugo de Manzana 1000 ml', 2600.00, 300, 1000,'NATURAL', NULL, NULL, 35.00, FALSE, NULL, NULL),
  ('B011','Jugo de Naranja 500 ml',  1600.00, 450,  500,'NATURAL', NULL, NULL, 40.00, FALSE, NULL, NULL),
  ('B012','Jugo de Naranja 1500 ml', 4200.00, 250, 1500,'NATURAL', NULL, NULL, 40.00, FALSE, NULL, NULL),
  ('B013','Jugo de Piña 500 ml',     1700.00, 350,  500,'NATURAL', NULL, NULL, 30.00, TRUE,  NULL, NULL),

  -- Aguas embotelladas
  ('B014','Agua Mineral 500 ml',      700.00, 2000,  500,'AGUA', NULL, NULL, NULL, NULL, 'mineral',    'Manantial Los Andes'),
  ('B015','Agua Mineral 1000 ml',    1200.00, 1500, 1000,'AGUA', NULL, NULL, NULL, NULL, 'mineral',    'Manantial Los Andes'),
  ('B016','Agua Mineral 2000 ml',    2000.00,  900, 2000,'AGUA', NULL, NULL, NULL, NULL, 'mineral',    'Manantial Los Andes'),
  ('B017','Agua Purificada 500 ml',   600.00, 2500,  500,'AGUA', NULL, NULL, NULL, NULL, 'purificada', 'Planta Santiago'),
  ('B018','Agua Purificada 1500 ml', 1400.00, 1200, 1500,'AGUA', NULL, NULL, NULL, NULL, 'purificada', 'Planta Santiago'),
  ('B019','Agua Saborizada 500 ml',   900.00,  800,  500,'AGUA', NULL, NULL, NULL, NULL, 'saborizada', 'Planta Santiago');

INSERT INTO clientes (rut, nombre, direccion, telefono) VALUES
  ('12345678-9','Almacén Don Pedro',       'Av. Providencia 1234, Santiago',    '+56912345678'),
  ('98765432-1','Supermercado El Sol',     'Av. Libertador 567, Santiago',      '+56923456789'),
  ('11111111-1','Minimarket Los Aromos',   'Calle Los Aromos 89, Valparaíso',   '+56934567890'),
  ('15432109-8','Distribuidora Central',   'Av. Matta 456, Santiago',           '+56945678901'),
  ('19283746-5','Restaurante La Esquina',  'Av. Italia 789, Viña del Mar',      '+56956789012'),
  ('20112233-4','Botillería La Palmera',   'Calle Palma 234, Santiago',         '+56967890123'),
  ('21334455-6','Cafetería Aroma',         'Av. Apoquindo 5678, Santiago',      '+56978901234'),
  ('22445566-7','Kiosco Estación',         'Av. Central 345, Rancagua',         '+56989012345'),
  ('23556677-8','Almacén Doña Rosa',       'Calle Las Flores 78, Concepción',   '+56990123456'),
  ('24667788-9','Supermercado Norte',      'Av. Norte 5678, Antofagasta',       '+56901234567');


INSERT INTO despachos (numero_despacho, fecha, rut_cliente, estado) VALUES
  ('D001','2024-11-15','12345678-9','CONFIRMADO'),
  ('D002','2024-11-18','98765432-1','CONFIRMADO'),
  ('D003','2024-11-20','11111111-1','CANCELADO'),
  ('D004','2024-11-22','15432109-8','CONFIRMADO'),
  ('D005','2024-11-25','19283746-5','CONFIRMADO'),
  ('D006','2024-11-28','20112233-4','CONFIRMADO'),
  ('D007','2024-12-01','21334455-6','CONFIRMADO'),
  ('D008','2024-12-03','22445566-7','CANCELADO'),
  ('D009','2024-12-04','23556677-8','CONFIRMADO'),
  ('D010','2024-12-05','24667788-9','CONFIRMADO');


INSERT INTO detalle_despacho (numero_despacho, codigo_producto, cantidad, precio_unitario) VALUES
  
  ('D001','B001',  50,  800.00),
  ('D001','B005',  30, 1000.00),
  ('D001','B014', 100,  700.00),
  
  ('D002','B002',  80, 1100.00),
  ('D002','B009',  40, 1500.00),
  
  ('D003','B007',  20,  750.00),
  
  ('D004','B003',  30, 1800.00),
  ('D004','B010',  20, 2600.00),
  ('D004','B015',  50, 1200.00),
  
  ('D005','B006',  15, 2500.00),
  ('D005','B011',  25, 1600.00),
  ('D005','B017', 100,  600.00),
  
  ('D006','B008',  40, 1700.00),
  ('D006','B013',  30, 1700.00),
  
  ('D007','B001',  60,  800.00),
  ('D007','B009',  20, 1500.00),
  ('D007','B019',  40,  900.00),
  
  ('D008','B016',  30, 2000.00),
  
  ('D009','B002', 100, 1100.00),
  ('D009','B005',  50, 1000.00),
  ('D009','B014', 150,  700.00),
  ('D009','B017', 200,  600.00),
  
  ('D010','B012',  10, 4200.00),
  ('D010','B018',  80, 1400.00);

SELECT 'Productos por tipo:' AS verificacion;
SELECT tipo, COUNT(*) AS cantidad FROM productos GROUP BY tipo;

SELECT 'Despachos por estado:' AS verificacion;
SELECT estado, COUNT(*) AS cantidad FROM despachos GROUP BY estado;

SELECT 'Totales por despacho confirmado:' AS verificacion;
SELECT d.numero_despacho,
       SUM(dd.cantidad)                                  AS total_unidades,
       FORMAT(SUM(dd.cantidad * dd.precio_unitario), 0)  AS total_monto
FROM despachos d
JOIN detalle_despacho dd ON dd.numero_despacho = d.numero_despacho
WHERE d.estado = 'CONFIRMADO'
GROUP BY d.numero_despacho
ORDER BY d.numero_despacho;