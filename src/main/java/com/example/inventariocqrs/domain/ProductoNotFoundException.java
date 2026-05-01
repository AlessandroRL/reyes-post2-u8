package com.example.inventariocqrs.domain;

public class ProductoNotFoundException extends RuntimeException {

    public ProductoNotFoundException(String productoId) {
        super("No se encontró el producto con id %s".formatted(productoId));
    }
}
