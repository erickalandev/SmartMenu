CREATE TABLE item_pedido (
     id BIGINT AUTO_INCREMENT PRIMARY KEY,
     pedidoId VARCHAR(255) NOT NULL,
     nome VARCHAR(100) NOT NULL,
     quantidade INT NOT NULL,
     precoUnitario DECIMAL(10,2) NOT NULL
);