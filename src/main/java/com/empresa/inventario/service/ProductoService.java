package com.empresa.inventario.service;

import com.empresa.inventario.dto.ProductoDTO;
import com.empresa.inventario.dto.ProductoRequest;
import com.empresa.inventario.entity.Producto;
import com.empresa.inventario.exception.ResourceNotFoundException;
import com.empresa.inventario.repository.ProductoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Servicio de negocio de Producto. Contiene las reglas de negocio y orquesta
 * el acceso a datos a través del repositorio.
 */
@Service
@Transactional(readOnly = true)
public class ProductoService {

    private final ProductoRepository productoRepository;

    public ProductoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    public List<ProductoDTO> listarTodos() {
        return productoRepository.findAll().stream()
                .map(ProductoDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public ProductoDTO obtenerPorId(Long id) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado con id: " + id));
        return ProductoDTO.fromEntity(producto);
    }

    @Transactional
    public ProductoDTO crear(ProductoRequest request) {
        if (request.getSku() != null && productoRepository.existsBySku(request.getSku())) {
            throw new IllegalArgumentException("Ya existe un producto con el SKU: " + request.getSku());
        }
        Producto producto = Producto.builder()
                .nombre(request.getNombre())
                .sku(request.getSku())
                .descripcion(request.getDescripcion())
                .precio(request.getPrecio())
                .stock(request.getStock())
                .categoria(request.getCategoria())
                .activo(request.getActivo())
                .build();
        return ProductoDTO.fromEntity(productoRepository.save(producto));
    }

    @Transactional
    public ProductoDTO actualizar(Long id, ProductoRequest request) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado con id: " + id));

        if (request.getSku() != null && !request.getSku().equals(producto.getSku())
                && productoRepository.existsBySku(request.getSku())) {
            throw new IllegalArgumentException("Ya existe un producto con el SKU: " + request.getSku());
        }

        producto.setNombre(request.getNombre());
        producto.setSku(request.getSku());
        producto.setDescripcion(request.getDescripcion());
        producto.setPrecio(request.getPrecio());
        producto.setStock(request.getStock());
        producto.setCategoria(request.getCategoria());
        producto.setActivo(request.getActivo());

        return ProductoDTO.fromEntity(productoRepository.save(producto));
    }

    @Transactional
    public void eliminar(Long id) {
        if (!productoRepository.existsById(id)) {
            throw new ResourceNotFoundException("Producto no encontrado con id: " + id);
        }
        productoRepository.deleteById(id);
    }
}