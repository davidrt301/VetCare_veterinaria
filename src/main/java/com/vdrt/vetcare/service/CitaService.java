package com.vdrt.vetcare.service;

import com.vdrt.vetcare.dto.cita.CitaRequest;
import com.vdrt.vetcare.dto.cita.CitaResponse;

import java.util.List;

public interface CitaService {
    List<CitaResponse> listarTodos();

    CitaResponse buscarPorId(Long id);

    CitaResponse crear(CitaRequest request);

    CitaResponse actualizar(Long id, CitaRequest request);

    void eliminar(Long id);
}
