package com.eduardo_azaldegui_02.app.service;

import com.eduardo_azaldegui_02.app.model.Product;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface ProductService {
    Flux<Product> findAll();
    Flux<Product> findByActivo();
    Mono<Product> findById(String id);
    Mono<Product> save(Product product);
    Mono<Product> update(String id, Product product);
    Mono<Void> delete(String id);
    Mono<Product> desactivar(String id);
}
