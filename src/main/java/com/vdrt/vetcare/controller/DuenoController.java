package com.vdrt.vetcare.controller;

import com.vdrt.vetcare.model.Dueno;
import com.vdrt.vetcare.service.DuenoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/duenos")
public class DuenoController {

    private final DuenoService duenoService;

    public DuenoController(DuenoService duenoService) {
        this.duenoService = duenoService;
    }

    @GetMapping
    ResponseEntity<List<Dueno>> listarTodos() {
        return ResponseEntity.ok(duenoService.listarTodos());
    }
}
