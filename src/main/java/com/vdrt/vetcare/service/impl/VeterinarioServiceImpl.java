package com.vdrt.vetcare.service.impl;

import com.vdrt.vetcare.dto.veterinario.VeterinarioRequest;
import com.vdrt.vetcare.dto.veterinario.VeterinarioResponse;
import com.vdrt.vetcare.exception.RecursoNoEncontradoException;
import com.vdrt.vetcare.model.Veterinario;
import com.vdrt.vetcare.repository.VeterinarioRepository;
import com.vdrt.vetcare.service.VeterinarioService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VeterinarioServiceImpl implements VeterinarioService {

    private final VeterinarioRepository veterinarioRepository;

    public VeterinarioServiceImpl(VeterinarioRepository veterinarioRepository) {
        this.veterinarioRepository = veterinarioRepository;
    }

    @Override
    public List<VeterinarioResponse> listarTodos() {
        return veterinarioRepository.findAll().stream().map(this::toResponse).toList();
    }

    @Override
    public VeterinarioResponse buscarPorId(Long id) {
        Veterinario vet = veterinarioRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No existe un veterinario con id " + id));
        return toResponse(vet);
    }

    @Override
    public VeterinarioResponse crear(VeterinarioRequest request) {
        Veterinario vet = new Veterinario();
        vet.setNombre(request.nombre());
        vet.setEspecialidad(request.especialidad());
        vet.setTarjetaProfesional(request.tarjetaProfesional());

        Veterinario guardado = veterinarioRepository.save(vet);
        return toResponse(guardado);
    }

    @Override
    public VeterinarioResponse actualizar(Long id, VeterinarioRequest request) {
        Veterinario vet = veterinarioRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No existe un veterinario con id " + id));

        vet.setNombre(request.nombre());
        vet.setEspecialidad(request.especialidad());
        vet.setTarjetaProfesional(request.tarjetaProfesional());

        Veterinario actualizado = veterinarioRepository.save(vet);
        return toResponse(actualizado);
    }

    @Override
    public void eliminar(Long id) {
        if (!veterinarioRepository.existsById(id)) {
            throw new RecursoNoEncontradoException("No existe un veterinario con id " + id);
        }
        veterinarioRepository.deleteById(id);
    }

    private VeterinarioResponse toResponse(Veterinario vet) {
        return new VeterinarioResponse(
                vet.getId(), vet.getNombre(), vet.getEspecialidad(), vet.getTarjetaProfesional()
        );
    }
}
//20:20