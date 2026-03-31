package com.programacion4.unidad3ej4.feature.producto.services.impl.domain;

import org.springframework.stereotype.Service;

import com.programacion4.unidad3ej4.feature.producto.services.interfaces.domain.IProductoGetService;
import com.programacion4.unidad3ej4.feature.producto.services.interfaces.commons.IProductoFindByIdService;
import com.programacion4.unidad3ej4.feature.producto.mappers.ProductoMapper;
import com.programacion4.unidad3ej4.feature.producto.dtos.response.ProductoResponseDto;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class ProductoGetService implements IProductoGetService {
    
    private final IProductoFindByIdService productoFindByIdService;

    @Override
    public ProductoResponseDto getById(Long id) {
        return ProductoMapper.toResponseDto(productoFindByIdService.execute(id));
    }
}
