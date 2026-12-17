package com.fco.orderfood.domain.repository;

import com.fco.orderfood.domain.model.FormaPagamento;

import java.util.List;

public interface FormaPagamentoRepository {
    List<FormaPagamento> listar();
    FormaPagamento cadastrar(FormaPagamento formaPagamento);
    FormaPagamento buscarPorId(Long id);
    FormaPagamento alterar(FormaPagamento formaPagamento, Long id);
    void remover(FormaPagamento formaPagamento);

}
