package com.programacion4.unidad3ej4.feature.producto.services.impl.commons;

import org.springframework.stereotype.Service;

import com.programacion4.unidad3ej4.config.exceptions.NotFoundException;
import com.programacion4.unidad3ej4.feature.producto.models.Producto;
import com.programacion4.unidad3ej4.feature.producto.repositories.IProductoRepository;
import com.programacion4.unidad3ej4.feature.producto.services.interfaces.commons.IProductoFindByIdService;

import lombok.AllArgsConstructor;
import java.util.Optional;
@Service
@AllArgsConstructor
public class ProductoFindByIdService implements IProductoFindByIdService {
    
    private final IProductoRepository productoRepository;

    @Override
    public Producto execute(Long id) {

        Optional<Producto> producto = productoRepository.findByIdAndEstaEliminadoFalse(id);

        if (producto.isEmpty()) {
            throw new NotFoundException("Producto no encontrado");
        }

        return producto.get();
    }
}
