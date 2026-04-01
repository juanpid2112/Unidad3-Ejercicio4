package com.programacion4.unidad3ej4.feature.producto.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.programacion4.unidad3ej4.feature.producto.models.Producto;
import com.programacion4.unidad3ej4.feature.producto.repositories.IProductoRepository;

import java.util.Random;

@Configuration
public class ProductoDataLoader {

    private static final String[] TIPOS_PRODUCTO = {
            "Remera", "Buzo", "Pantalón", "Campera", "Chomba", "Zapatillas", "Gorra"
    };

    private static final String[] DESCRIPCIONES = {
            "de algodón premium", "estilo oversize", "con detalles bordados", 
            "impermeable", "de temporada invierno", "edición limitada"
    };

    @Bean
    public CommandLineRunner cargarDatos(IProductoRepository productoRepository) {
        return args -> {
            // 1. Verificamos si ya hay datos
            if (productoRepository.count() > 0) {
                return;
            }
            // 3. Crear Productos Aleatorios
            Random random = new Random();
            int cantidad = 5 + random.nextInt(6); // Entre 5 y 10 productos

            for (int i = 0; i < cantidad; i++) {
                String tipo = TIPOS_PRODUCTO[random.nextInt(TIPOS_PRODUCTO.length)];
                String desc = DESCRIPCIONES[random.nextInt(DESCRIPCIONES.length)];
                
                Producto producto = new Producto();
                producto.setNombre(tipo + " " + (i + 1));
                producto.setCodigo("PROD-" + (1000 + i));
                producto.setDescripcion(tipo + " " + desc);
                
                double precioAleatorio = 1500.0 + (8000.0 * random.nextDouble());
                producto.setPrecio(Math.round(precioAleatorio * 100.0) / 100.0);
                
                producto.setStock(10 + random.nextInt(91));
                producto.setEstaEliminado(false);

                productoRepository.save(producto);
            }
            
            System.out.println(">> Se han precargado 3 categorías y " + cantidad + " productos con sus relaciones.");
        };
    }
}