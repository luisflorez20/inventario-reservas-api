package com.empresa.inventario.repository;

import com.empresa.inventario.entity.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositorio de Producto. Spring Data JPA genera automáticamente las
 * operaciones CRUD sobre la tabla productos.
 */
@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {

    boolean existsBySku(String sku);
}