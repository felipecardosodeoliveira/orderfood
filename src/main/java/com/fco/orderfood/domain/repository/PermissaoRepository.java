package com.fco.orderfood.domain.repository;

import com.fco.orderfood.domain.model.Permissao;

import java.util.List;

public interface PermissaoRepository {
    List<Permissao> listar();
    Permissao cadastrar(Permissao permissao);
    Permissao buscarPorId(Long id);
    Permissao alterar(Permissao permissao, Long id);
    void remover(Permissao permissao);
}
