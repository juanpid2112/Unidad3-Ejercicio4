package com.programacion4.unidad3ej4.feature.producto.services.impl.domain;

import org.springframework.stereotype.Service;

import com.programacion4.unidad3ej4.feature.producto.services.interfaces.domain.IProductoPatchService;
import com.programacion4.unidad3ej4.feature.producto.services.interfaces.commons.IProductoFindByIdService;
import com.programacion4.unidad3ej4.feature.producto.repositories.IProductoRepository;
import com.programacion4.unidad3ej4.feature.producto.mappers.ProductoMapper;
import com.programacion4.unidad3ej4.feature.producto.dtos.request.ProductoUpdateRequestDto;
import com.programacion4.unidad3ej4.feature.producto.dtos.response.ProductoResponseDto;
import com.programacion4.unidad3ej4.feature.producto.services.interfaces.commons.ICategoriaFindByIdService;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class ProductoPatchService implements IProductoPatchService {
    
    private final IProductoFindByIdService productoFindByIdService;

    private final IProductoRepository productoRepository;
    
    private final ICategoriaFindByIdService categoriaFindByIdService;

    @Override
    public ProductoResponseDto patch(Long id, ProductoUpdateRequestDto dto) {
        return ProductoMapper.toResponseDto(
            productoRepository.save(
                ProductoMapper.toPatchEntity(
                    dto, 
                    productoFindByIdService.execute(id),
                    categoriaFindByIdService.execute(dto.getCategoriaId())
                ))
            );
    }
}
