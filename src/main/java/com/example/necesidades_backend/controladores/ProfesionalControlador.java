package com.example.necesidades_backend.controladores;

import com.example.necesidades_backend.modelos.Profesional;
import com.example.necesidades_backend.modelos.dto.ProfesionalDTO;
import com.example.necesidades_backend.servicios.ProfesionalServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/profesionales")
public class ProfesionalControlador {

    @Autowired
    private ProfesionalServicio servicio;

    @PostMapping
    public ResponseEntity<Profesional> registrar(@Validated @RequestBody ProfesionalDTO dto) {
        Profesional nuevo = servicio.registrarProfesional(dto);
        return ResponseEntity.ok(nuevo);
    }

    @GetMapping
    public ResponseEntity<List<Profesional>> listar() {
        return ResponseEntity.ok(servicio.listarProfesionales());
    }



}


