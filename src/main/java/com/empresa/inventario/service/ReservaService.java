package com.empresa.inventario.service;

import com.empresa.inventario.dto.ReservaDTO;
import com.empresa.inventario.dto.ReservaRequest;
import com.empresa.inventario.entity.Producto;
import com.empresa.inventario.entity.Reserva;
import com.empresa.inventario.exception.ResourceNotFoundException;
import com.empresa.inventario.repository.ProductoRepository;
import com.empresa.inventario.repository.ReservaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Servicio de negocio de Reserva. Valida la existencia del producto y el
 * stock disponible antes de crear una reserva.
 */
@Service
@Transactional(readOnly = true)
public class ReservaService {

    private final ReservaRepository reservaRepository;
    private final ProductoRepository productoRepository;

    public ReservaService(ReservaRepository reservaRepository,
                          ProductoRepository productoRepository) {
        this.reservaRepository = reservaRepository;
        this.productoRepository = productoRepository;
    }

    public List<ReservaDTO> listarTodas() {
        return reservaRepository.findAll().stream()
                .map(ReservaDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public ReservaDTO obtenerPorId(Long id) {
        Reserva reserva = reservaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Reserva no encontrada con id: " + id));
        return ReservaDTO.fromEntity(reserva);
    }

    @Transactional
    public ReservaDTO crear(ReservaRequest request) {
        Producto producto = productoRepository.findById(request.getProductoId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Producto no encontrado con id: " + request.getProductoId()));

        if (!Boolean.TRUE.equals(producto.getActivo())) {
            throw new IllegalArgumentException("El producto no se encuentra activo");
        }

        if (producto.getStock() < request.getCantidad()) {
            throw new IllegalArgumentException("Stock insuficiente. Disponible: " + producto.getStock());
        }

        // Descontar stock reservado
        producto.setStock(producto.getStock() - request.getCantidad());
        productoRepository.save(producto);

        Reserva reserva = Reserva.builder()
                .producto(producto)
                .cantidad(request.getCantidad())
                .emailUsuario(request.getEmailUsuario())
                .estado(Reserva.Estado.PENDIENTE)
                .build();

        return ReservaDTO.fromEntity(reservaRepository.save(reserva));
    }

    @Transactional
    public ReservaDTO actualizarEstado(Long id, Reserva.Estado nuevoEstado) {
        Reserva reserva = reservaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Reserva no encontrada con id: " + id));
        reserva.setEstado(nuevoEstado);
        return ReservaDTO.fromEntity(reservaRepository.save(reserva));
    }
}