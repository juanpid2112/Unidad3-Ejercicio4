package com.programacion4.unidad3ej4.feature.producto.services.impl.domain;

import org.springframework.stereotype.Service;

import com.programacion4.unidad3ej4.feature.producto.services.interfaces.domain.IProductoDeleteService;
import com.programacion4.unidad3ej4.feature.producto.services.interfaces.commons.IProductoFindByIdService;
import com.programacion4.unidad3ej4.feature.producto.repositories.IProductoRepository;
import com.programacion4.unidad3ej4.feature.producto.models.Producto;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class ProductoDeleteService implements IProductoDeleteService {
    
    private final IProductoFindByIdService productoFindByIdService;

    private final IProductoRepository productoRepository;

    @Override
    public void delete(Long id) {

        Producto producto = productoFindByIdService.execute(id);

        producto.setEstaEliminado(true);
        
        productoRepository.save(producto);
    }
}
