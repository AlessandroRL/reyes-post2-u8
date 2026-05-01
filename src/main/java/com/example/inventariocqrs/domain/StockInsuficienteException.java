package com.example.inventariocqrs.domain;

public class StockInsuficienteException extends RuntimeException {

    private final ProductoId productoId;
    private final int stockDisponible;
    private final int unidadesSolicitadas;

    public StockInsuficienteException(ProductoId productoId, int stockDisponible, int unidadesSolicitadas) {
        super("Stock insuficiente para el producto %s. Disponible: %d, solicitado: %d".formatted(
                productoId,
                stockDisponible,
                unidadesSolicitadas
        ));
        this.productoId = productoId;
        this.stockDisponible = stockDisponible;
        this.unidadesSolicitadas = unidadesSolicitadas;
    }

    public ProductoId getProductoId() {
        return productoId;
    }

    public int getStockDisponible() {
        return stockDisponible;
    }

    public int getUnidadesSolicitadas() {
        return unidadesSolicitadas;
    }
}
