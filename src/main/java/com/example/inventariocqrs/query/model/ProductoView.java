package com.example.inventariocqrs.query.model;

import com.example.inventariocqrs.domain.Producto;

import java.math.BigDecimal;

public record ProductoView(
        String id,
        String nombre,
        String categoria,
        BigDecimal precioUnitario,
        int stockDisponible,
        String estadoStock
) {

    public static ProductoView from(Producto producto) {
        return new ProductoView(
                producto.getId().toString(),
                producto.getNombre(),
                producto.getCategoria(),
                producto.getPrecioUnitario(),
                producto.getStockDisponible(),
                calcularEstado(producto.getStockDisponible())
        );
    }

    public static String calcularEstado(int stock) {
        if (stock == 0) {
            return "AGOTADO";
        }
        if (stock < 5) {
            return "BAJO";
        }
        return "DISPONIBLE";
    }
}
