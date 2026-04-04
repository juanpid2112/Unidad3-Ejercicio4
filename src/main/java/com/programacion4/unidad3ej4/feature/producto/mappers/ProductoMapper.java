package com.programacion4.unidad3ej4.feature.producto.mappers;

import java.util.List;
import java.util.stream.StreamSupport;

import com.programacion4.unidad3ej4.feature.producto.dtos.request.ProductoCreateRequestDto;
import com.programacion4.unidad3ej4.feature.producto.dtos.request.ProductoUpdateRequestDto;
import com.programacion4.unidad3ej4.feature.producto.dtos.response.ProductoResponseDto;
import com.programacion4.unidad3ej4.feature.producto.models.Producto;
import com.programacion4.unidad3ej4.feature.producto.models.Categoria;

public class ProductoMapper {
    
    public static Producto toEntity(ProductoCreateRequestDto dto, Categoria categoria) {
        return Producto.builder()
                .nombre(dto.getNombre())
                .codigo(dto.getCodigo())
                .descripcion(dto.getDescripcion())
                .precio(dto.getPrecio())
                .stock(dto.getStock())
                .categoria(categoria)
                .build();
    }

    public static ProductoResponseDto toResponseDto(Producto producto) {
        return ProductoResponseDto.builder()
                .id(producto.getId())
                .nombre(producto.getNombre())
                .codigo(producto.getCodigo())
                .descripcion(producto.getDescripcion())
                .precio(producto.getPrecio())
                .stock(producto.getStock())
                .categoria(CategoriaMapper.toDto(producto.getCategoria()))
                .build();
    }

    public static List<ProductoResponseDto> toResponseDtoList(Iterable<Producto> productos) {
        return StreamSupport.stream(productos.spliterator(), false)
                .map(ProductoMapper::toResponseDto)
                .toList();
    }

    public static Producto toUpdateEntity(ProductoUpdateRequestDto dto, Producto producto, Categoria categoria) {
        return Producto.builder()
                .id(producto.getId())
                .nombre(dto.getNombre())
                .codigo(dto.getCodigo())
                .descripcion(dto.getDescripcion())
                .precio(dto.getPrecio())
                .stock(dto.getStock())
                .estaEliminado(producto.isEstaEliminado())
                .categoria(categoria)
                .build();
    }

    public static Producto toPatchEntity(ProductoUpdateRequestDto dto, Producto producto, Categoria categoria) {
        return Producto.builder()
                .id(producto.getId())
                .nombre(producto.getNombre())
                .codigo(producto.getCodigo())
                .descripcion(producto.getDescripcion())
                .precio(dto.getPrecio() != null ? dto.getPrecio() : producto.getPrecio())
                .stock(dto.getStock() != null ? dto.getStock() : producto.getStock())
                .categoria(categoria.equals(null) ? producto.getCategoria() : categoria)
                .estaEliminado(producto.isEstaEliminado())
                .build();
    }
}
