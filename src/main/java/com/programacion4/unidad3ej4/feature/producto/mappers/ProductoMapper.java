package com.programacion4.unidad3ej4.feature.producto.mappers;

import java.util.List;
import java.util.stream.StreamSupport;

import com.programacion4.unidad3ej4.feature.producto.dtos.request.ProductoCreateRequestDto;
import com.programacion4.unidad3ej4.feature.producto.dtos.request.ProductoUpdateRequestDto;
import com.programacion4.unidad3ej4.feature.producto.dtos.response.ProductoResponseDto;
import com.programacion4.unidad3ej4.feature.producto.models.Producto;

public class ProductoMapper {
    
    public static Producto toEntity(ProductoCreateRequestDto dto) {
        return Producto.builder()
                .nombre(dto.getNombre())
                .codigo(dto.getCodigo())
                .descripcion(dto.getDescripcion())
                .precio(dto.getPrecio())
                .stock(dto.getStock())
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
                .build();
    }

    public static List<ProductoResponseDto> toResponseDtoList(Iterable<Producto> productos) {
        return StreamSupport.stream(productos.spliterator(), false)
                .map(ProductoMapper::toResponseDto)
                .toList();
    }

    public static Producto toUpdateEntity(ProductoUpdateRequestDto dto, Producto producto) {
        return Producto.builder()
                .id(producto.getId())
                .nombre(dto.getNombre())
                .codigo(dto.getCodigo())
                .descripcion(dto.getDescripcion())
                .precio(dto.getPrecio())
                .stock(dto.getStock())
                .estaEliminado(producto.isEstaEliminado())
                .build();
    }

    public static Producto toPatchEntity(ProductoUpdateRequestDto dto, Producto producto) {
        return Producto.builder()
                .id(producto.getId())
                .nombre(producto.getNombre())
                .codigo(producto.getCodigo())
                .descripcion(producto.getDescripcion())
                .precio(dto.getPrecio() != null ? dto.getPrecio() : producto.getPrecio())
                .stock(dto.getStock() != null ? dto.getStock() : producto.getStock())
                .estaEliminado(producto.isEstaEliminado())
                .build();
    }
}
