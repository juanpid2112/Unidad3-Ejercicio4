package com.programacion4.unidad3ej4.feature.producto.controllers.patch;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.programacion4.unidad3ej4.config.BaseResponse;
import com.programacion4.unidad3ej4.feature.producto.dtos.request.ProductoUpdateRequestDto;
import com.programacion4.unidad3ej4.feature.producto.dtos.response.ProductoResponseDto;
import com.programacion4.unidad3ej4.feature.producto.services.interfaces.domain.IProductoPatchService;

import org.springframework.web.bind.annotation.RequestMapping;

import lombok.AllArgsConstructor;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/productos")
@AllArgsConstructor
public class ProductoPatchController {
    
    private final IProductoPatchService productoPatchService;

    @PatchMapping("/{id}")
    public ResponseEntity<BaseResponse<ProductoResponseDto>> patch(
        @PathVariable Long id, 
        @Valid @RequestBody ProductoUpdateRequestDto dto
    ) {
        return ResponseEntity.status(HttpStatus.OK).body(
            BaseResponse.ok(
                productoPatchService.patch(id, dto), 
                "Producto actualizado correctamente"
            )
        );
    }
}
