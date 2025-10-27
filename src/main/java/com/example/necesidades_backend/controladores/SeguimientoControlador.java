package com.example.necesidades_backend.controladores;

import com.example.necesidades_backend.modelos.Seguimiento;
import com.example.necesidades_backend.modelos.dto.SeguimientoDTO;
import com.example.necesidades_backend.servicios.SeguimientoServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/seguimientos")
public class SeguimientoControlador {

    @Autowired
    private SeguimientoServicio servicio;

    // ✅ Registrar nuevo seguimiento
    @PostMapping
    public ResponseEntity<Seguimiento> registrar(@Validated @RequestBody SeguimientoDTO dto) {
        Seguimiento nuevo = servicio.registrarSeguimiento(dto);
        return ResponseEntity.ok(nuevo);
    }
}
