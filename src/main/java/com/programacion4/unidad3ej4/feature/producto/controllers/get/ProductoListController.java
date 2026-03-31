package com.programacion4.unidad3ej4.feature.producto.controllers.get;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.programacion4.unidad3ej4.config.BaseResponse;
import com.programacion4.unidad3ej4.feature.producto.dtos.response.ProductoResponseDto;
import com.programacion4.unidad3ej4.feature.producto.services.interfaces.domain.IProductoListService;

import org.springframework.web.bind.annotation.RequestMapping;

import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/productos")
@AllArgsConstructor
public class ProductoListController {

    private final IProductoListService productoListService;

    @GetMapping
    public ResponseEntity<BaseResponse<List<ProductoResponseDto>>> list() {
        return ResponseEntity.ok(
            BaseResponse.ok(
                productoListService.list(), 
                "Productos encontrados correctamente"
            )
        );
    }
}
