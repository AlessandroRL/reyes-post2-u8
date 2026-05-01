package com.example.inventariocqrs.infrastructure.persistence;

import com.example.inventariocqrs.command.repository.ProductoWriteRepository;
import com.example.inventariocqrs.domain.Producto;
import com.example.inventariocqrs.domain.ProductoId;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class JpaProductoWriteRepository implements ProductoWriteRepository {

    private final SpringDataProductoJpaRepository jpaRepository;

    public JpaProductoWriteRepository(SpringDataProductoJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Producto guardar(Producto producto) {
        ProductoJpaEntity entity = ProductoJpaEntity.fromDomain(producto);
        ProductoJpaEntity saved = jpaRepository.save(entity);
        return saved.toDomain();
    }

    @Override
    public Optional<Producto> buscarPorId(ProductoId id) {
        return jpaRepository.findById(id.toString()).map(ProductoJpaEntity::toDomain);
    }

    @Override
    public void eliminar(ProductoId id) {
        jpaRepository.deleteById(id.toString());
    }
}
