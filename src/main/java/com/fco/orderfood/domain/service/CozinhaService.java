package com.fco.orderfood.domain.service;

import com.fco.orderfood.domain.exceptions.EntidadeEmUsoException;
import com.fco.orderfood.domain.exceptions.EntidadeNaoEncontradaException;
import com.fco.orderfood.domain.model.Cozinha;
import com.fco.orderfood.domain.repository.CozinhaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CozinhaService {

    @Autowired
    private CozinhaRepository cozinhaRepository;

    public List<Cozinha> listar() {
        return cozinhaRepository.listar();
    }

    public Cozinha buscarPorId(Long id) {
        return cozinhaRepository.buscarPorId(id);
    }

    public Cozinha cadastrar(Cozinha cozinha) {
        return cozinhaRepository.cadastrar(cozinha);
    }

    public Cozinha atualizar(Cozinha cozinha, Long id) {
        try {
            return cozinhaRepository.alterar(cozinha, id);
        } catch (EmptyResultDataAccessException e) {
            throw new EntidadeNaoEncontradaException(String.format("Não existe cadastro de cozinha com código %d ", id));
        }
    }    

    public void remover(Long id) {
        try {
            cozinhaRepository.remover(id);
        } catch (EmptyResultDataAccessException e) {
            throw new EntidadeNaoEncontradaException(String.format("Não existe cadastro de cozinha com código %d ", id));
        } catch (DataIntegrityViolationException e) {
            throw new EntidadeEmUsoException(String.format("Cozinha de código %d não pode ser removida, pois está em uso. ", id));
        }
    }
}
