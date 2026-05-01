package com.example.inventariocqrs.query.handler;

import com.example.inventariocqrs.query.ListarProductosQuery;
import com.example.inventariocqrs.query.model.ProductoView;
import com.example.inventariocqrs.query.repository.ProductoReadRepository;
import org.springframework.stereotype.Component;

import java.util.Comparator;
import java.util.List;

@Component
public class ListarProductosQueryHandler {

    private final ProductoReadRepository readRepo;

    public ListarProductosQueryHandler(ProductoReadRepository readRepo) {
        this.readRepo = readRepo;
    }

    public List<ProductoView> handle(ListarProductosQuery query) {
        return readRepo.buscarTodos().stream()
                .filter(producto -> query.soloDisponibles() ? producto.stockDisponible() > 0 : true)
                .sorted(Comparator.comparing(ProductoView::nombre))
                .toList();
    }
}
