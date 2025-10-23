package com.example.necesidades_backend.controladores;

import com.example.necesidades_backend.modelos.dto.NecesidadApoyoDTO;
import com.example.necesidades_backend.modelos.NecesidadApoyo;
import com.example.necesidades_backend.servicios.NecesidadApoyoServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/necesidades")
public class NecesidadApoyoControlador {

    @Autowired
    private NecesidadApoyoServicio servicio;

    @PostMapping
    public ResponseEntity<NecesidadApoyo> registrar(@Validated @RequestBody NecesidadApoyoDTO dto) {
        NecesidadApoyo nueva = servicio.registrarNecesidad(dto);
        return ResponseEntity.ok(nueva);
    }

    @GetMapping("/estudiante/{id}")
    public ResponseEntity<?> listarPorEstudiante(@PathVariable("id") Long id) {
        return ResponseEntity.ok(servicio.listarPorEstudiante(id));
    }

    //Nuevo Endpoint PUT
    @PutMapping("/{id}")
        public ResponseEntity<NecesidadApoyo> actualizar(
                @PathVariable("id") Long id,
                @Validated @RequestBody NecesidadApoyoDTO dto) {

            NecesidadApoyo actualizada = servicio.actualizarNecesidad(id,dto);
            return ResponseEntity.ok(actualizada);
    }
    //Nuevo Endpoint DELETE
    @DeleteMapping("/{id}")
        public ResponseEntity<String> eliminar(@PathVariable("id") Long id) {
            servicio.eliminarNecesidad(id);
            return ResponseEntity.ok("Necesidad eliminada correctamente con id: " + id);
        }


    @PutMapping("/{idNecesidad}/profesional/{idProfesional}")
    public ResponseEntity<NecesidadApoyo> asignarProfesional(
            @PathVariable(name = "idNecesidad") Long idNecesidad,
            @PathVariable(name = "idProfesional") Long idProfesional) {

        NecesidadApoyo actualizada = servicio.asignarProfesional(idNecesidad, idProfesional);
        return ResponseEntity.ok(actualizada);
    }


}
