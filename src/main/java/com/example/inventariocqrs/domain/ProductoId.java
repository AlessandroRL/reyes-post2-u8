package com.example.inventariocqrs.domain;

import java.util.Objects;
import java.util.UUID;

public final class ProductoId {

    private final String value;

    public ProductoId(String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("El identificador del producto es obligatorio");
        }
        this.value = value;
    }

    public static ProductoId nuevo() {
        return new ProductoId(UUID.randomUUID().toString());
    }

    public static ProductoId from(String value) {
        return new ProductoId(value);
    }

    public String value() {
        return value;
    }

    @Override
    public String toString() {
        return value;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductoId productoId)) {
            return false;
        }
        return Objects.equals(value, productoId.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }
}
