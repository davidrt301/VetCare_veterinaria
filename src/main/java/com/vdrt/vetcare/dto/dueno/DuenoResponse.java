package com.vdrt.vetcare.dto.dueno;

public record DuenoResponse(
        Long id,
        String nombre,
        String apellido,
        String documento,
        String telefono,
        String email
) {
}
