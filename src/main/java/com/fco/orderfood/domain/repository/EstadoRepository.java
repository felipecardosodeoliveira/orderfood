package com.fco.orderfood.domain.repository;

import com.fco.orderfood.domain.model.Estado;

import java.util.List;

public interface EstadoRepository {
    List<Estado> listar();
    Estado cadastrar(Estado estado);
    Estado buscarPorId(Long id);
    Estado alterar(Estado estado, Long id);
    void remover(Estado estado);
}
