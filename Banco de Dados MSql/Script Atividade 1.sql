CREATE SCHEMA Empresa;
USE Empresa;

CREATE TABLE Funcionarios (
id_funcionario INT AUTO_INCREMENT PRIMARY KEY,
nome VARCHAR(100) NOT NULL,
idade VARCHAR(50) NOT NULL );

CREATE TABLE Salarios (
id_salario INT AUTO_INCREMENT PRIMARY KEY,
id_funcionario INT NOT NULL,
valor_salario DECIMAL(10,2) NOT NULL,
FOREIGN KEY (id_funcionario) REFERENCES Funcionarios (id_funcionario));

INSERT INTO Funcionarios (nome, idade, cargo) VALUES
('Mirian', '25','Administrador'),
('Emerson', '26','Sócio'),
('Carla', '31','Operador');

INSERT INTO Salarios (id_funcionario, valor_salario) VALUES
(1, 3500.00),
(2, 10000.00),
(3, 1620.00);

DESCRIBE Funcionarios;

ALTER TABLE Funcionarios
ADD COLUMN cargo VARCHAR(60) NOT NULL;


UPDATE Salarios
SET valor_salario = 4400.00
WHERE id_funcionario = 1;

DELETE FROM Salarios
WHERE id_funcionario = 3;

DELETE FROM Funcionarios
WHERE id_funcionario = 3;


SELECT Funcionarios.nome, Funcionarios.cargo, Salarios.valor_salario
FROM Funcionarios
JOIN Salarios ON Funcionarios.id_funcionario = Salarios.id_funcionario;

SELECT Funcionarios.cargo, AVG(Salarios.valor_salario) AS salario_medio
FROM Funcionarios
JOIN Salarios ON Funcionarios.id_funcionario = Salarios.id_funcionario
GROUP BY Funcionarios.cargo;

SELECT Funcionarios.nome, Salarios.valor_salario, Funcionarios.cargo
FROM Funcionarios
JOIN Salarios ON Funcionarios.id_funcionario = Salarios.id_funcionario;