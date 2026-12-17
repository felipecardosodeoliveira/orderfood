package com.fco.orderfood.domain.repository;

import com.fco.orderfood.domain.model.Cozinha;

import java.util.List;

public interface CozinhaRepository {
    List<Cozinha> listar();
    Cozinha cadastrar(Cozinha cozinha);
    Cozinha buscarPorId(Long id);
    Cozinha alterar(Cozinha cozinha, Long id);
    void remover(Long id);
}
