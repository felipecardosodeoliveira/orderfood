package com.fco.orderfood.infrastructure.repositories;

import com.fco.orderfood.domain.model.Cozinha;
import com.fco.orderfood.domain.repository.CozinhaRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityNotFoundException;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Component
public class CozinhaRepositoryImplements implements CozinhaRepository {

    @PersistenceContext
    private EntityManager manager;

    @Override
    public List<Cozinha> listar() {
        TypedQuery<Cozinha> query = manager.createQuery("from Cozinha", Cozinha.class);
        return query.getResultList();
    }

    @Override
    @Transactional
    public Cozinha cadastrar(Cozinha cozinha) {
        return manager.merge(cozinha);
    }

    @Override
    public Cozinha buscarPorId(Long id) {
        return manager.find(Cozinha.class, id);
    }

    @Override
    @Transactional
    public Cozinha alterar(Cozinha cozinha, Long id) {
        Cozinha existente = buscarPorId(id);

        if (existente == null) {
            throw new EmptyResultDataAccessException(1);
        }

        existente.setNome(cozinha.getNome());
        return manager.merge(existente);
    }

    @Override
    @Transactional
    public void remover(Long id) {
        Cozinha cozinha = buscarPorId(id);

        if (cozinha == null) {
            throw new EmptyResultDataAccessException(1);
        }

        manager.remove(cozinha);
    }
}
