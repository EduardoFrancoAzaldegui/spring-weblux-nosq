package com.eduardo_azaldegui_02.app.repository;

import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import com.eduardo_azaldegui_02.app.model.Product;
import reactor.core.publisher.Flux;

public interface ProductRepository extends ReactiveMongoRepository<Product, String> {
    Flux<Product> findByActivo(Boolean activo);
}
