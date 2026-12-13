package com.empresa.inventario.controller;

import com.empresa.inventario.dto.ReservaDTO;
import com.empresa.inventario.dto.ReservaRequest;
import com.empresa.inventario.entity.Reserva;
import com.empresa.inventario.service.ReservaService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reservas")
public class ReservaController {

    private final ReservaService reservaService;

    public ReservaController(ReservaService reservaService) {
        this.reservaService = reservaService;
    }

    @GetMapping
    public ResponseEntity<List<ReservaDTO>> listar() {
        return ResponseEntity.ok(reservaService.listarTodas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ReservaDTO> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(reservaService.obtenerPorId(id));
    }

    @PostMapping
    public ResponseEntity<ReservaDTO> crear(@Valid @RequestBody ReservaRequest request) {
        return ResponseEntity.ok(reservaService.crear(request));
    }

    @PutMapping("/{id}/estado")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ReservaDTO> actualizarEstado(@PathVariable Long id,
                                                       @RequestParam Reserva.Estado estado) {
        return ResponseEntity.ok(reservaService.actualizarEstado(id, estado));
    }
}