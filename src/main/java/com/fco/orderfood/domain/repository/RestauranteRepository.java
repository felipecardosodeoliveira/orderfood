package com.fco.orderfood.domain.repository;

import com.fco.orderfood.domain.model.Restaurante;

import java.util.List;

public interface RestauranteRepository {
    List<Restaurante> listar();
    Restaurante cadastrar(Restaurante restaurante);
    Restaurante buscarPorId(Long id);
    Restaurante alterar(Restaurante restaurante, Long id);
    void remover(Restaurante restaurante);
}
