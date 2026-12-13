package com.empresa.inventario.repository;

import com.empresa.inventario.entity.Reserva;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repositorio de Reserva con operaciones CRUD y consulta por producto.
 */
@Repository
public interface ReservaRepository extends JpaRepository<Reserva, Long> {

    List<Reserva> findByProductoId(Long productoId);
}