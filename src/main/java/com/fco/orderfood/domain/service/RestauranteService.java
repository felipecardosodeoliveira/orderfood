package com.fco.orderfood.domain.service;

import com.fco.orderfood.domain.exceptions.EntidadeNaoEncontradaException;
import com.fco.orderfood.domain.model.Cozinha;
import com.fco.orderfood.domain.model.Restaurante;
import com.fco.orderfood.domain.repository.RestauranteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class RestauranteService {

    @Autowired
    private RestauranteRepository restauranteRepository;

    @Autowired
    private CozinhaService cozinhaService;

    public List<Restaurante> listar() {
        return restauranteRepository.listar();
    }

    public Restaurante buscarPorId(Long id) {
        return restauranteRepository.buscarPorId(id);
    }

    @Transactional
    public Restaurante cadastrar(Restaurante restaurante) {
        Cozinha cozinha = cozinhaService.buscarPorId(restaurante.getCozinha().getId());
        restaurante.setCozinha(cozinha);
        return restauranteRepository.cadastrar(restaurante);
    }

    @Transactional
    public Restaurante atualizar(Restaurante restaurante, Long id) {
        Restaurante restauranteExistente = buscarPorId(id);

        if (restauranteExistente == null) {
            throw new EntidadeNaoEncontradaException(String.format("Não existe cadastro de restaurante com o código %d ", id));
        }

        Cozinha cozinha = cozinhaService.buscarPorId(restaurante.getCozinha().getId());

        if (cozinha == null) {
            throw new EntidadeNaoEncontradaException(String.format("Não existe cadastro de cozinha com o código %d ", restaurante.getCozinha().getId()));
        }

        restauranteExistente.setAberto(restaurante.getAberto());
        restauranteExistente.setAtivo(restaurante.getAtivo());
        restauranteExistente.setNome(restaurante.getNome());
        restauranteExistente.setDataAtualizacao(restaurante.getDataAtualizacao());
        restauranteExistente.setCozinha(cozinha);

        return restauranteRepository.alterar(restauranteExistente);
    }

    @Transactional
    public void remover(Long id) {
        Restaurante restaurante = buscarPorId(id);

        if (restaurante == null) {
            throw new EntidadeNaoEncontradaException(String.format("Não existe cadastro de restaurante com o código %d ", id));
        }

        restauranteRepository.remover(restaurante);

    }




}
