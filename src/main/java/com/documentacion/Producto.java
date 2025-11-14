package com.documentacion;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Producto {
    private Long id;
    private String nombre;
    private String categoria;
    private BigDecimal precio;
    private Integer stock;
    private LocalDate fechaIngreso;
    private boolean activo;
}
