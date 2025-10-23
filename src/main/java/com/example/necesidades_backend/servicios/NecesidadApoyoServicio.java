package com.example.necesidades_backend.servicios;

import com.example.necesidades_backend.modelos.NecesidadApoyo;
import com.example.necesidades_backend.modelos.Profesional;
import com.example.necesidades_backend.modelos.dto.NecesidadApoyoDTO;
import com.example.necesidades_backend.repositorios.INecesidadApoyoRepositorio;
import com.example.necesidades_backend.repositorios.IProfesionalRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;


@Service
public class NecesidadApoyoServicio {

    @Autowired
    private INecesidadApoyoRepositorio repositorio;

    //  Metodo usado en tu controlador para registrar
    public NecesidadApoyo registrarNecesidad(NecesidadApoyoDTO dto) {
        NecesidadApoyo necesidad = new NecesidadApoyo();
        necesidad.setTipo(dto.getTipo());
        necesidad.setDescripcion(dto.getDescripcion());
        necesidad.setFecha(dto.getFecha());
        necesidad.setIdEstudiante(dto.getIdEstudiante());
        return repositorio.save(necesidad);
    }

    //  Metodo para listar necesidades por estudiante     (punto 2 del Trello)
    public List<NecesidadApoyoDTO> listarPorEstudiante(Long idEstudiante) {
        return repositorio.findByIdEstudiante(idEstudiante)
                .stream()
                .map(n -> new NecesidadApoyoDTO(
                        n.getId(),
                        n.getTipo(),
                        n.getDescripcion(),
                        n.getFecha(),
                        n.getIdEstudiante()
                ))
                .collect(Collectors.toList());
    }

    // Nuevo metodo para actualizar una necesidad

    public NecesidadApoyo actualizarNecesidad(Long id, NecesidadApoyoDTO dto) {
        // Buscar la necesidad existente
        NecesidadApoyo existente = repositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("Necesidad no encontrada con id: " + id));

        // Actualizar campos
        existente.setTipo(dto.getTipo());
        existente.setDescripcion(dto.getDescripcion());
        existente.setFecha(dto.getFecha());
        existente.setIdEstudiante(dto.getIdEstudiante());

        // Guardar cambios
        return repositorio.save(existente);
    }

    //  Nuevo metodo para eliminar una necesidad por su ID
    public void eliminarNecesidad(Long id) {
        // Verificar si existe antes de eliminar
        NecesidadApoyo existente = repositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("No se encontró la necesidad con id: " + id));

        // Eliminar si existe
        repositorio.deleteById(existente.getId());
    }


    @Autowired
    private ProfesionalServicio profesionalServicio;

    public NecesidadApoyo asignarProfesional(Long idNecesidad, Long idProfesional) {
        // Buscar la necesidad de apoyo por su ID
        NecesidadApoyo necesidad = repositorio.findById(idNecesidad)
                .orElseThrow(() -> new RuntimeException("❌ Necesidad no encontrada con id: " + idNecesidad));

        // Buscar el profesional por su ID
        Profesional profesional = profesionalServicio.obtenerPorId(idProfesional)
                .orElseThrow(() -> new RuntimeException("❌ Profesional no encontrado con id: " + idProfesional));

        // Asignar el profesional a la necesidad
        necesidad.setProfesional(profesional);

        // Guardar los cambios
        return repositorio.save(necesidad);
    }

}