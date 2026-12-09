INSERT INTO tb_cozinhas(nome) VALUES("Chinesa");
INSERT INTO tb_cozinhas(nome) VALUES("Tailandesa");

INSERT INTO tb_restaurantes(nome, aberto, ativo, taxa_frete, data_cadastro, data_atualizacao, cozinha_id) VALUES('Dona benta', true, true, 0.05, '2024-01-02T10:20:01', '2024-01-02T10:20:01', 1);

INSERT INTO tb_formas_pagamento(descricao) VALUES("PIX");