DROP TABLE IF EXISTS manequim;
DROP TABLE IF EXISTS roupa;
DROP TABLE IF EXISTS loja;
DROP TABLE IF EXISTS bicicleta;
DROP TABLE IF EXISTS trilha;
DROP TABLE IF EXISTS penteado;

CREATE TABLE loja (
    id_loja          SERIAL        PRIMARY KEY,
    nome             VARCHAR(80)   NOT NULL,
    cidade           VARCHAR(80)   NOT NULL,
    quantidade_pecas INTEGER       NOT NULL DEFAULT 0 CHECK (quantidade_pecas >= 0)
);

CREATE TABLE roupa (
    id_roupa  SERIAL         PRIMARY KEY,
    tipo      VARCHAR(60)    NOT NULL,
    tamanho   VARCHAR(10)    NOT NULL,
    preco     NUMERIC(10,2)  NOT NULL CHECK (preco >= 0)
);

CREATE TABLE manequim (
    id_manequim  SERIAL        PRIMARY KEY,
    altura       NUMERIC(6,2)  NOT NULL CHECK (altura >= 0),
    angulo_giro  INTEGER       NOT NULL DEFAULT 0 CHECK (angulo_giro BETWEEN 0 AND 359),
    id_roupa     INTEGER       NULL
                 REFERENCES roupa (id_roupa) ON DELETE SET NULL
);

CREATE TABLE bicicleta (
    id_bicicleta  SERIAL        PRIMARY KEY,
    marca         VARCHAR(60)   NOT NULL,
    marcha_atual  INTEGER       NOT NULL DEFAULT 1 CHECK (marcha_atual BETWEEN 1 AND 21),
    velocidade    NUMERIC(6,2)  NOT NULL DEFAULT 0 CHECK (velocidade >= 0)
);

CREATE TABLE trilha (
    id_trilha    SERIAL        PRIMARY KEY,
    nome         VARCHAR(80)   NOT NULL,
    extensao_km  NUMERIC(8,2)  NOT NULL CHECK (extensao_km >= 0),
    dificuldade  INTEGER       NOT NULL CHECK (dificuldade BETWEEN 1 AND 5)
);

CREATE TABLE penteado (
    id_penteado     SERIAL        PRIMARY KEY,
    estilo          VARCHAR(60)   NOT NULL,
    comprimento_cm  NUMERIC(6,2)  NOT NULL CHECK (comprimento_cm >= 0),
    cor             VARCHAR(40)   NOT NULL
);
