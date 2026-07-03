package com.vdrt.vetcare.service;

import com.vdrt.vetcare.dto.mascota.MascotaRequest;
import com.vdrt.vetcare.dto.mascota.MascotaResponse;

import java.util.List;

public interface MascotaService {
    List<MascotaResponse> listarTodos();
    MascotaResponse buscarPorId(Long id);
    MascotaResponse crear(MascotaRequest request);
    MascotaResponse actualizar(Long id, MascotaRequest request);
    void eliminar(Long id);
}
