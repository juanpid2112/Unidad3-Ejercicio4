package com.programacion4.unidad3ej4.feature.producto.services.impl.domain;

import java.util.List;

import com.programacion4.unidad3ej4.feature.producto.dtos.response.ProductoResponseDto;
import com.programacion4.unidad3ej4.feature.producto.mappers.ProductoMapper;
import com.programacion4.unidad3ej4.feature.producto.repositories.IProductoRepository;
import com.programacion4.unidad3ej4.feature.producto.services.interfaces.domain.IProductoListService;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class ProductoListService implements IProductoListService {

    private final IProductoRepository productoRepository;

    @Override
    public List<ProductoResponseDto> list() {
        return ProductoMapper.toResponseDtoList(productoRepository.findAllByEstaEliminadoFalse());
    }
}
