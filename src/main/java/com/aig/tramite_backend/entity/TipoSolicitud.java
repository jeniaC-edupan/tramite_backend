package com.aig.tramite_backend.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

@Entity
@Table(name = "tipo_solicitud")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TipoSolicitud {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;

    @Column(name = "fecha_creacion", nullable = false)
    private Instant fechaCreacion;

    @PrePersist
    public void prePersist() {
        this.fechaCreacion = Instant.now();
    }
}