package com.programacion4.unidad3ej4.feature.producto.services.impl.commons;

import org.springframework.stereotype.Service;

import com.programacion4.unidad3ej4.feature.producto.services.interfaces.commons.ICategoriaFindByIdService;
import com.programacion4.unidad3ej4.feature.producto.repositories.ICategoriaRepository;

import lombok.AllArgsConstructor;
import java.util.Optional;
import com.programacion4.unidad3ej4.config.exceptions.NotFoundException;
import com.programacion4.unidad3ej4.feature.producto.models.Categoria;

@Service
@AllArgsConstructor
public class CategoriaFindByIdService implements ICategoriaFindByIdService {
    
    private final ICategoriaRepository categoriaRepository;

    @Override
    public Categoria execute(Long id) {
        Optional<Categoria> categoria = categoriaRepository.findById(id);

        if (categoria.isEmpty()) {
            throw new NotFoundException("Categoria no encontrada");
        }

        return categoria.get();
    }
}
