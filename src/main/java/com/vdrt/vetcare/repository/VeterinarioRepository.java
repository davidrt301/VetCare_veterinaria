package com.vdrt.vetcare.repository;

import com.vdrt.vetcare.model.Veterinario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VeterinarioRepository extends JpaRepository<Veterinario, Long> {
}
