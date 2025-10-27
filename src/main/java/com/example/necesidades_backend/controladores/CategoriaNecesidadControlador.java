package com.example.necesidades_backend.controladores;

import com.example.necesidades_backend.modelos.CategoriaNecesidad;
import com.example.necesidades_backend.modelos.dto.CategoriaNecesidadDTO;
import com.example.necesidades_backend.servicios.CategoriaNecesidadServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/categorias-necesidad")
public class CategoriaNecesidadControlador {

    @Autowired
    private CategoriaNecesidadServicio servicio;

    @PostMapping
    public ResponseEntity<?> registrar(@Validated @RequestBody CategoriaNecesidadDTO dto) {
        try {
            CategoriaNecesidad nueva = servicio.registrarCategoria(dto);
            return ResponseEntity.ok(nueva);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
