CREATE TABLE comanda (
     id VARCHAR(255) PRIMARY KEY,
     numeroMesa INT NOT NULL,
     valorTotal DECIMAL(10,2) NOT NULL,
     status VARCHAR(20) NOT NULL,
     dataFechamento DATETIME NULL
);