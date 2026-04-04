package com.programacion4.unidad3ej4.feature.producto.mappers;

import com.programacion4.unidad3ej4.feature.producto.dtos.response.CategoriaResponseDTO;
import com.programacion4.unidad3ej4.feature.producto.models.Categoria;

public class CategoriaMapper {

    public static CategoriaResponseDTO toDto (Categoria categoria) {
        return CategoriaResponseDTO.builder()
                .id(categoria.getId())
                .nombre(categoria.getNombre())
                .build();
    }    
}