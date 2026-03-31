package com.programacion4.unidad3ej4.feature.producto.controllers.delete;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.programacion4.unidad3ej4.config.BaseResponse;
import com.programacion4.unidad3ej4.feature.producto.services.interfaces.domain.IProductoDeleteService;

import org.springframework.web.bind.annotation.RequestMapping;

import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/productos")
@AllArgsConstructor
public class ProductoDeleteController {
    
    private final IProductoDeleteService productoDeleteService;

    @DeleteMapping("/{id}")
    public ResponseEntity<BaseResponse<Void>> delete(@PathVariable Long id) {
        productoDeleteService.delete(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(
            BaseResponse.ok(null, 
                "Producto eliminado correctamente"
            )
        );
    }
}