package com.empresa.inventario.dto;

import com.empresa.inventario.entity.Reserva;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;

import java.time.LocalDateTime;

/**
 * DTO de respuesta de Reserva.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReservaDTO {

    private Long id;
    private Long productoId;
    private String productoNombre;
    private Integer cantidad;
    private String emailUsuario;
    private Reserva.Estado estado;
    private LocalDateTime fechaReserva;

    public static ReservaDTO fromEntity(Reserva reserva) {
        return ReservaDTO.builder()
                .id(reserva.getId())
                .productoId(reserva.getProducto().getId())
                .productoNombre(reserva.getProducto().getNombre())
                .cantidad(reserva.getCantidad())
                .emailUsuario(reserva.getEmailUsuario())
                .estado(reserva.getEstado())
                .fechaReserva(reserva.getFechaReserva())
                .build();
    }
}