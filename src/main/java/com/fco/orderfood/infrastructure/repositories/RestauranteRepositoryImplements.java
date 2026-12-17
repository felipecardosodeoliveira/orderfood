package com.fco.orderfood.infrastructure.repositories;

import com.fco.orderfood.domain.model.Restaurante;
import com.fco.orderfood.domain.repository.RestauranteRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class RestauranteRepositoryImplements implements RestauranteRepository {

    @PersistenceContext
    private EntityManager manager;

    @Override
    public List<Restaurante> listar() {
        TypedQuery<Restaurante> query = manager.createQuery("from Restaurante", Restaurante.class);
        return query.getResultList();
    }

    @Override
    public Restaurante cadastrar(Restaurante restaurante) {
        return null;
    }

    @Override
    public Restaurante buscarPorId(Long id) {
        return null;
    }

    @Override
    public Restaurante alterar(Restaurante restaurante, Long id) {
        return null;
    }

    @Override
    public void remover(Restaurante restaurante) {

    }
}
