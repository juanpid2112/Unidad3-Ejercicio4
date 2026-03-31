package com.programacion4.unidad3ej4.feature.producto.services.impl.domain;

import org.springframework.stereotype.Service;

import com.programacion4.unidad3ej4.utils.StringCapitalize;
import com.programacion4.unidad3ej4.feature.producto.models.Producto;
import com.programacion4.unidad3ej4.feature.producto.dtos.request.ProductoUpdateRequestDto;
import com.programacion4.unidad3ej4.feature.producto.dtos.response.ProductoResponseDto;
import com.programacion4.unidad3ej4.feature.producto.mappers.ProductoMapper;
import com.programacion4.unidad3ej4.feature.producto.repositories.IProductoRepository;
import com.programacion4.unidad3ej4.feature.producto.services.interfaces.commons.IProductoFindByIdService;
import com.programacion4.unidad3ej4.feature.producto.services.interfaces.domain.IProductoPutService;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class ProductoUpdateService implements IProductoPutService {

    private final IProductoFindByIdService productoFindByIdService;

    private final IProductoRepository productoRepository;

    @Override
    public ProductoResponseDto update(Long id, ProductoUpdateRequestDto dto) {

        dto.setNombre(StringCapitalize.capitalize(dto.getNombre()));
        dto.setDescripcion(StringCapitalize.capitalize(dto.getDescripcion()));

        Producto productoAActualizar = ProductoMapper.toUpdateEntity(dto, productoFindByIdService.execute(id));

        return ProductoMapper.toResponseDto(productoRepository.save(productoAActualizar));
    }
}
