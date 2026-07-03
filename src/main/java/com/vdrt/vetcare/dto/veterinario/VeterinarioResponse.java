package com.vdrt.vetcare.dto.veterinario;

public record VeterinarioResponse(
        Long id,
        String nombre,
        String especialidad,
        String tarjetaProfesional
) {
}
