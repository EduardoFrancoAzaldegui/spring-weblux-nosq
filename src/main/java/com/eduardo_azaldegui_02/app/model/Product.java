package com.eduardo_azaldegui_02.app.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Document(collection = "product")
public class Product {

    @Id
    private String id;
    private String nombre;
    private String descripcion;
    private BigDecimal precio;
    private Integer stock;
    private String categoria;
    private String marca;
    private Boolean activo;
    private LocalDateTime fechaCreacion;
    
}
