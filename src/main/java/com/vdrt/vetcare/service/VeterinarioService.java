package com.vdrt.vetcare.service;

import com.vdrt.vetcare.dto.veterinario.VeterinarioRequest;
import com.vdrt.vetcare.dto.veterinario.VeterinarioResponse;

import java.util.List;

public interface VeterinarioService {

    List<VeterinarioResponse> listarTodos();

    VeterinarioResponse buscarPorId(Long id);

    VeterinarioResponse crear(VeterinarioRequest request);

    VeterinarioResponse actualizar(Long id, VeterinarioRequest request);

    void eliminar(Long id);
}
