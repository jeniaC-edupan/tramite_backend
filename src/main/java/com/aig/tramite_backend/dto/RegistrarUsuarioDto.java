package com.aig.tramite_backend.dto;

public record RegistrarUsuarioDto(
        String nombre,
        String apellido,
        String cedula,
        String correo,
        String password,
        Long paisId,
        Long rolId,
        Long estadoId
) {}