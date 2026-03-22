-- Script DDL para criar as tabelas do DB do projeto.
-- Iniciando com DROP TABLE para evitar erros de tabela já existente, caso o script seja executado mais de uma vez.
-- Como User e Role são palavras reservadas, por isto inseri TB_ como prefixo em todos os nomes.
DROP TABLE TB_Operacao CASCADE CONSTRAINTS;
DROP TABLE TB_CriptoAtivo CASCADE CONSTRAINTS;
DROP TABLE TB_Carteira CASCADE CONSTRAINTS;
DROP TABLE TB_Empresa CASCADE CONSTRAINTS;
DROP TABLE TB_Usuario CASCADE CONSTRAINTS;
DROP TABLE TB_Status CASCADE CONSTRAINTS;
DROP TABLE TB_Tipo CASCADE CONSTRAINTS;
DROP TABLE TB_Role CASCADE CONSTRAINTS;

-- Após os DROP TABLE, podemos criar as tabelas com suas respectivas colunas e tipos de dados.
CREATE TABLE TB_Role (
    id NUMBER(1,0) PRIMARY KEY,
    nome VARCHAR2(10) NOT NULL
);
CREATE TABLE TB_Tipo (
    id NUMBER(1,0) PRIMARY KEY,
    nome VARCHAR2(10) NOT NULL
);
CREATE TABLE TB_Status (
    id NUMBER(1,0) PRIMARY KEY,
    nome VARCHAR2(10) NOT NULL
);

CREATE TABLE TB_Usuario(
    id NUMBER(19,0) PRIMARY KEY,
    nome VARCHAR2(100) NOT NULL,
    cpf VARCHAR2(11) UNIQUE NOT NULL,
    email VARCHAR2(255) UNIQUE NOT NULL,
    senha CLOB NOT NULL,
    id_Role NUMBER(1,0) NOT NULL,
    id_Status NUMBER(1,0) DEFAULT 1 NOT NULL,
    token CLOB NOT NULL,
    CONSTRAINT fk_Usuario_Role FOREIGN KEY (id_Role) REFERENCES TB_Role(id),
    CONSTRAINT fk_Usuario_Status FOREIGN KEY (id_Status) REFERENCES TB_Status(id)
    
);
CREATE TABLE TB_Empresa (
    id NUMBER(19,0) PRIMARY KEY,
    nome VARCHAR2(100) NOT NULL,
    razao_Social VARCHAR2(100) UNIQUE NOT NULL,
    cnpj VARCHAR2(14) UNIQUE NOT NULL,
    saldo_Disponivel NUMBER(19,2) DEFAULT 0.00 NOT NULL,
    limite_operacao NUMBER(19,2) DEFAULT 10000.00 NOT NULL,
    id_User NUMBER(19,0) NOT NULL,
    CONSTRAINT fk_Empresa_Usuario FOREIGN KEY (id_User) REFERENCES TB_Usuario(id)
);

CREATE TABLE TB_Carteira(
    id NUMBER(19,0) PRIMARY KEY,
    nome VARCHAR2(100) NOT NULL,
    saldo_Total NUMBER(19,2) DEFAULT 0.00 NOT NULL,
    id_Empresa NUMBER(19,0) NOT NULL,
    CONSTRAINT fk_Carteira_Empresa FOREIGN KEY (id_Empresa) REFERENCES TB_Empresa(id)
);
CREATE TABLE TB_CriptoAtivo(
    id NUMBER (19,0) PRIMARY KEY,
    nome VARCHAR2(100) NOT NULL,
    evolucao NUMBER(19,2) DEFAULT 0.00 NOT NULL,
    id_Carteira NUMBER(19,0) NOT NULL,
    CONSTRAINT fk_CriptoAtivo_Carteira FOREIGN KEY (id_Carteira) REFERENCES TB_Carteira(id)
);
CREATE TABLE TB_Operacao (
    id NUMBER(19,0) PRIMARY KEY,
    op_status char(1) NOT NULL,
    quantidade number(19,0) NOT NULL,
    valor NUMBER(19,2) DEFAULT 0.00 NOT NULL,
    id_Tipo NUMBER(1,0) NOT NULL,
    id_Carteira NUMBER(19,0) NOT NULL,
    id_CriptoAtivo NUMBER(19,0) NOT NULL,
    CONSTRAINT fk_Operacao_Tipo FOREIGN KEY (id_Tipo) REFERENCES TB_Tipo(id),
    CONSTRAINT fk_Operacao_Carteira FOREIGN KEY (id_Carteira) REFERENCES TB_Carteira(id),
    CONSTRAINT fk_Operacao_CriptoAtivo FOREIGN KEY (id_CriptoAtivo) REFERENCES TB_CriptoAtivo(id),
    CONSTRAINT chk_Status CHECK (op_Status in ('T','F')) -- Check para garantir status booleano, T = True e F = False.
);

-- Adicionando index no nome da empresa e nome criptoativo para melhorar performance.
-- Não adicionei em outras colunas que normalmente são usadas para busca, pois PK e UNIQUE já criam index automaticamente.
CREATE INDEX idx_Nome_Empresa ON TB_Empresa(nome);
CREATE INDEX idx_Nome_CriptoAtivo ON TB_CriptoAtivo(nome);