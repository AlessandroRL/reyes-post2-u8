package com.example.inventariocqrs.adapter.web;

public record ActualizarStockRequest(
        int delta,
        String motivo
) {
}
