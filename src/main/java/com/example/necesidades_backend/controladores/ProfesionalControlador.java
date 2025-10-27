package com.example.necesidades_backend.controladores;

import com.example.necesidades_backend.modelos.Profesional;
import com.example.necesidades_backend.modelos.dto.NecesidadApoyoDTO;
import com.example.necesidades_backend.modelos.dto.ProfesionalDTO;
import com.example.necesidades_backend.servicios.NecesidadApoyoServicio;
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

    @Autowired
    private NecesidadApoyoServicio necesidadApoyoServicio; //

    // ✅ Registrar profesional
    @PostMapping
    public ResponseEntity<Profesional> registrar(@Validated @RequestBody ProfesionalDTO dto) {
        Profesional nuevo = servicio.registrarProfesional(dto);
        return ResponseEntity.ok(nuevo);
    }

    // ✅ Listar todos los profesionales
    @GetMapping
    public ResponseEntity<List<Profesional>> listar() {
        return ResponseEntity.ok(servicio.listarProfesionales());
    }

    // ✅ Consultar necesidades asignadas a un profesional (punto 7)
    @GetMapping("/{id}/necesidades")
    public ResponseEntity<List<NecesidadApoyoDTO>> listarNecesidadesPorProfesional(@PathVariable("id") Long id) {
        List<NecesidadApoyoDTO> necesidades = necesidadApoyoServicio.listarPorProfesional(id);
        return ResponseEntity.ok(necesidades);
       }

    // ✅ Actualizar datos de un profesional
    @PutMapping("/{id}")
    public ResponseEntity<Profesional> actualizarProfesional(
            @PathVariable("id") Long id,
            @Validated @RequestBody ProfesionalDTO dto) {

        Profesional actualizado = servicio.actualizarProfesional(id, dto);
        return ResponseEntity.ok(actualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminarProfesional(@PathVariable("id") Long id) {
        try {
            servicio.eliminarProfesional(id);
            return ResponseEntity.ok("✅ Profesional eliminado correctamente.");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }


}


