package com.example.inventariocqrs.infrastructure.persistence;

import com.example.inventariocqrs.domain.Producto;
import com.example.inventariocqrs.domain.ProductoId;
import com.example.inventariocqrs.query.model.ProductoView;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;

@Entity
@Table(name = "productos")
public class ProductoJpaEntity {

    @Id
    private String id;

    @Column(nullable = false)
    private String nombre;

    private String categoria;

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal precioUnitario;

    @Column(nullable = false)
    private int stockDisponible;

    protected ProductoJpaEntity() {
    }

    private ProductoJpaEntity(String id, String nombre, String categoria, BigDecimal precioUnitario, int stockDisponible) {
        this.id = id;
        this.nombre = nombre;
        this.categoria = categoria;
        this.precioUnitario = precioUnitario;
        this.stockDisponible = stockDisponible;
    }

    public static ProductoJpaEntity fromDomain(Producto producto) {
        return new ProductoJpaEntity(
                producto.getId().toString(),
                producto.getNombre(),
                producto.getCategoria(),
                producto.getPrecioUnitario(),
                producto.getStockDisponible()
        );
    }

    public Producto toDomain() {
        return new Producto(
                ProductoId.from(id),
                nombre,
                categoria,
                precioUnitario,
                stockDisponible
        );
    }

    public ProductoView toView() {
        return new ProductoView(
                id,
                nombre,
                categoria,
                precioUnitario,
                stockDisponible,
                ProductoView.calcularEstado(stockDisponible)
        );
    }

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCategoria() {
        return categoria;
    }

    public BigDecimal getPrecioUnitario() {
        return precioUnitario;
    }

    public int getStockDisponible() {
        return stockDisponible;
    }
}
