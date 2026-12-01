INSERT INTO loja (nome, cidade, quantidade_pecas) VALUES
  ('Loja Dorinho''s', 'São José dos Campos', 200),
  ('Boutique Central', 'Jacareí', 80);

INSERT INTO roupa (tipo, tamanho, preco) VALUES
  ('Terno', 'M', 899.90),
  ('Camisa', 'G', 129.90),
  ('Calça', 'P', 189.90);

INSERT INTO manequim (altura, angulo_giro, id_roupa) VALUES
  (180, 0, 1),
  (175, 90, NULL);

INSERT INTO bicicleta (marca, marcha_atual, velocidade) VALUES
  ('Caloi', 1, 0),
  ('Specialized', 7, 18.5);

INSERT INTO trilha (nome, extensao_km, dificuldade) VALUES
  ('Trilha da Mata', 12.5, 3),
  ('Estrada de Terra', 5.0, 1);

INSERT INTO penteado (estilo, comprimento_cm, cor) VALUES
  ('Liso', 30, 'preto'),
  ('Cacheado', 15, 'castanho');
