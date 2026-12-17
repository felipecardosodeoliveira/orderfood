package com.fco.orderfood.infrastructure.repositories;

import com.fco.orderfood.domain.model.Estado;
import com.fco.orderfood.domain.repository.EstadoRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Component
public class EstadoRepositoryImplements implements EstadoRepository {

    @PersistenceContext
    EntityManager manager;

    @Override
    public List<Estado> listar() {
        TypedQuery<Estado> query = manager.createQuery("from Estado", Estado.class);
        return query.getResultList();
    }

    @Override
    @Transactional
    public Estado cadastrar(Estado estado) {
        return manager.merge(estado);
    }

    @Override
    public Estado buscarPorId(Long id) {
        return manager.find(Estado.class, id);
    }

    @Override
    @Transactional
    public Estado alterar(Estado estado, Long id) {
        Estado estadoExistente = buscarPorId(id);
        estadoExistente.setNome(estado.getNome());
        return manager.merge(estadoExistente);
    }

    @Override
    @Transactional
    public void remover(Estado estado) {
        estado = buscarPorId(estado.getId());
        manager.remove(estado);
    }
}
