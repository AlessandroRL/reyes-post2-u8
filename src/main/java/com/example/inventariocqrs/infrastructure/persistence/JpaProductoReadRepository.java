package com.example.inventariocqrs.infrastructure.persistence;

import com.example.inventariocqrs.query.model.ProductoView;
import com.example.inventariocqrs.query.repository.ProductoReadRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class JpaProductoReadRepository implements ProductoReadRepository {

    private final SpringDataProductoJpaRepository jpaRepository;

    public JpaProductoReadRepository(SpringDataProductoJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Optional<ProductoView> buscarPorId(String productoId) {
        return jpaRepository.findById(productoId).map(ProductoJpaEntity::toView);
    }

    @Override
    public List<ProductoView> buscarTodos() {
        return jpaRepository.findAll().stream().map(ProductoJpaEntity::toView).toList();
    }
}
