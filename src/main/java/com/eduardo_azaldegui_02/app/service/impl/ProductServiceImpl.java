package com.eduardo_azaldegui_02.app.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.eduardo_azaldegui_02.app.model.Product;
import com.eduardo_azaldegui_02.app.repository.ProductRepository;
import com.eduardo_azaldegui_02.app.service.ProductService;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    @Override
    public Flux<Product> findAll() {
        return productRepository.findAll();
    }

    @Override
    public Flux<Product> findByActivo() {
        return productRepository.findByActivo(true);
    }

    @Override
    public Mono<Product> findById(String id) {
        return productRepository.findById(id);
    }

    @Override
    public Mono<Product> save(Product product) {
        if (product.getFechaCreacion() == null) {
            product.setFechaCreacion(LocalDateTime.now());
        }
        if (product.getActivo() == null) {
            product.setActivo(true);
        }
        return productRepository.save(product);
    }

    @Override
    public Mono<Product> update(String id, Product product) {
        return productRepository.findById(id)
                .flatMap(existingProduct -> {
                    existingProduct.setNombre(product.getNombre());
                    existingProduct.setDescripcion(product.getDescripcion());
                    existingProduct.setPrecio(product.getPrecio());
                    existingProduct.setStock(product.getStock());
                    existingProduct.setCategoria(product.getCategoria());
                    existingProduct.setMarca(product.getMarca());
                    if (product.getActivo() != null) {
                        existingProduct.setActivo(product.getActivo());
                    }
                    return productRepository.save(existingProduct);
                });
    }

    @Override
    public Mono<Void> delete(String id) {
        return productRepository.deleteById(id);
    }

    @Override
    public Mono<Product> desactivar(String id) {
        return productRepository.findById(id)
                .flatMap(existingProduct -> {
                    existingProduct.setActivo(false);
                    return productRepository.save(existingProduct);
                });
    }
}
