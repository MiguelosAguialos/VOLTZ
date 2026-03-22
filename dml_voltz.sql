--=====================================================================
-- INSERTS
--=====================================================================


-- Tabelas de Domínio
INSERT INTO TB_Role (id, nome) VALUES (1, 'Admin');
INSERT INTO TB_Role (id, nome) VALUES (2, 'User');

INSERT INTO TB_Tipo (id, nome) VALUES (1, 'Compra');
INSERT INTO TB_Tipo (id, nome) VALUES (2, 'Venda');
INSERT INTO TB_Tipo (id, nome) VALUES (3, 'Conversao');

INSERT INTO TB_Status (id, nome) VALUES (1, 'Ativo');
INSERT INTO TB_Status (id, nome) VALUES (2, 'Inativo');
INSERT INTO TB_Status (id, nome) VALUES (3, 'Deletado');

--Tabela Usuário
INSERT INTO TB_Usuario (id, nome,  cpf, email, senha, id_Role, token, id_Status) VALUES (0000000001, 'Admin', '00000000000', 'admnistrador@voltz.com', '1234000', 1, 'token1234', 1);
INSERT INTO TB_Usuario (id, nome,  cpf, email, senha, id_Role, token, id_Status) VALUES (0000000002, 'Neil Godman', '12345678910', 'neil.goodman@email.com', 'Senha000', 2, 'token4321', 1);
INSERT INTO TB_Usuario (id, nome,  cpf, email, senha, id_Role, token, id_Status) VALUES (0000000003, 'Nome Sobrenome', '12345678912', 'nome.sobrenome@email.com', 'SenhaS3gur@', 2, 'token41', 1);
INSERT INTO TB_Usuario (id, nome,  cpf, email, senha, id_Role, token, id_Status) VALUES (0000000004, 'Nome do Sobrenome', '12345633322', 'nome.sobrenome2@email.com', 'P455SS@f4', 2, 'token1231', 1);

--Tabela Empresa
INSERT INTO TB_Empresa (id, nome, razao_Social, cnpj, saldo_Disponivel, limite_Operacao, id_User) VALUES (0000000000000000001, 'Voltz', 'Voltz PBL Tio Patinhas', '12345678000199', 1000000.00, 50000.00, 0000000002);
INSERT INTO TB_Empresa (id, nome, razao_Social, cnpj, saldo_Disponivel, limite_Operacao, id_User) VALUES (0000000000000000002, 'Empresa', 'Empresa ficticia 2', '13445678000199', 1000.00, 5000.00, 0000000004);
INSERT INTO TB_Empresa (id, nome, razao_Social, cnpj, saldo_Disponivel, limite_Operacao, id_User) VALUES (0000000000000000003, 'GST', 'Gambiarra solucoes tecnologicas', '13545678000199', 11000.00, 5000.00, 0000000002);

--Tabela Carteira
INSERT INTO TB_Carteira (id, nome, saldo_Total, id_Empresa) VALUES (0000000000000000001, 'Voltz Carteira Convervadora', 100000000.00, 0000000000000000001);
INSERT INTO TB_Carteira (id, nome, saldo_Total, id_Empresa) VALUES (0000000000000000002, 'Voltz Carteira Balanceada', 1000000.00, 0000000000000000001);
INSERT INTO TB_Carteira (id, nome, saldo_Total, id_Empresa) VALUES (0000000000000000003, 'Carteira Empresa', 1000.00, 0000000000000000002);
INSERT INTO TB_Carteira (id, nome, saldo_Total, id_Empresa) VALUES (0000000000000000004, 'Carteira GST', 100.00, 0000000000000000003);

--Tabela CriptoAtivo
INSERT INTO TB_CriptoAtivo (id, nome, evolucao, id_Carteira) VALUES (0000000000000000001, 'Bitcoin', 4.42, 0000000000000000001);
INSERT INTO TB_CriptoAtivo (id, nome, evolucao, id_Carteira) VALUES (0000000000000000002, 'Ethereum', -1.12, 0000000000000000001);
INSERT INTO TB_CriptoAtivo (id, nome, evolucao, id_Carteira) VALUES (0000000000000000003, 'NFT', 60.00, 0000000000000000003);
INSERT INTO TB_CriptoAtivo (id, nome, evolucao, id_Carteira) VALUES (0000000000000000004, 'Ethereum', -1.12, 0000000000000000004);
INSERT INTO TB_CriptoAtivo (id, nome, evolucao, id_Carteira) VALUES (0000000000000000005, 'NFT', 60.00, 0000000000000000002);

--TABELA Operação
INSERT INTO TB_Operacao (id, op_status, quantidade, valor, id_Tipo, id_Carteira, id_Criptoativo ) VALUES (0000000000000000001, 'T', 70 , 50000.00, 1, 0000000000000000001, 0000000000000000002);
INSERT INTO TB_Operacao (id, op_status, quantidade, valor, id_Tipo, id_Carteira, id_Criptoativo ) VALUES (0000000000000000002, 'F', 20 , 500.00, 2, 0000000000000000001, 0000000000000000001);
INSERT INTO TB_Operacao (id, op_status, quantidade, valor, id_Tipo, id_Carteira, id_Criptoativo ) VALUES (0000000000000000003, 'T', 70 , 50000.00, 3, 0000000000000000003, 0000000000000000003);


--=====================================================================
-- UPDATES
--=====================================================================

UPDATE TB_Usuario SET nome =  'Neil Goodman' where id = 0000000002;
UPDATE TB_Empresa SET saldo_Disponivel = 1000000000.00 Where id = 1;
UPDATE TB_Operacao SET op_Status = 'T' WHERE id = 0000000000000000002;
UPDATE TB_Usuario SET id_Status = 3 WHERE id = 0000000004;

--=====================================================================
-- DELETES
--=====================================================================

DELETE FROM TB_Operacao WHERE id_Carteira = 0000000000000000003;
DELETE FROM TB_CriptoAtivo WHERE id_Carteira = 0000000000000000003;




--=====================================================================
-- SELECTS
--=====================================================================

-- Simples
SELECT id, nome, cpf, id_role FROM TB_Usuario;
SELECT id, nome, razao_Social FROM TB_Empresa; 

-- Com Filtro
SELECT id, nome, cpf FROM TB_Usuario WHERE email = 'neil.goodman@email.com';


-- Com Join
SELECT  u.nome AS Nome_Usuario,e.nome AS Nome_Empresa
FROM TB_Usuario u
JOIN TB_Empresa e ON e.id_User = u.id
JOIN TB_Carteira c ON c.id_Empresa = e.id
JOIN TB_CriptoAtivo ca ON ca.id_Carteira = c.id
WHERE ca.nome = 'Bitcoin';

SELECT u.nome AS Usuario, e.nome AS Empresa, c.nome AS Carteira
FROM TB_Usuario u
JOIN TB_Empresa e ON e.id_User = u.id
JOIN TB_Carteira c ON c.id_Empresa = e.id
WHERE c.saldo_Total < 10000.00;

COMMIT;