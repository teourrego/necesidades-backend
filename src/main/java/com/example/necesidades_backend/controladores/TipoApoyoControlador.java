package com.example.necesidades_backend.controladores;

import com.example.necesidades_backend.modelos.TipoApoyo;
import com.example.necesidades_backend.modelos.dto.TipoApoyoDTO;
import com.example.necesidades_backend.servicios.TipoApoyoServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tipos-apoyo")
public class TipoApoyoControlador {

    @Autowired
    private TipoApoyoServicio servicio;

    @PostMapping
    public ResponseEntity<TipoApoyo> registrar(@Validated @RequestBody TipoApoyoDTO dto) {
        TipoApoyo nuevo = servicio.registrarTipoApoyo(dto);
        return ResponseEntity.ok(nuevo);

    }
}
