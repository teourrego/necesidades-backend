package com.example.necesidades_backend.servicios;

import com.example.necesidades_backend.modelos.*;
import com.example.necesidades_backend.modelos.dto.NecesidadApoyoDTO;
import com.example.necesidades_backend.modelos.dto.ReporteTipoDTO;
import com.example.necesidades_backend.repositorios.INecesidadApoyoRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class NecesidadApoyoServicio {

    @Autowired
    private INecesidadApoyoRepositorio repositorio;

    @Autowired
    private ProfesionalServicio profesionalServicio;

    // ✅ Registrar necesidad (punto 1)
    public NecesidadApoyo registrarNecesidad(NecesidadApoyoDTO dto) {
        NecesidadApoyo necesidad = new NecesidadApoyo();
        necesidad.setTipo(dto.getTipo());
        necesidad.setDescripcion(dto.getDescripcion());
        necesidad.setFecha(dto.getFecha());
        necesidad.setPrioridad(dto.getPrioridad());

        // 🔥 Asignar estudiante correctamente
        Estudiante estudiante = new Estudiante();
        estudiante.setId(dto.getIdEstudiante());
        necesidad.setEstudiante(estudiante);

        return repositorio.save(necesidad);
    }

    // ✅ Listar necesidades por estudiante (punto 2)
    public List<NecesidadApoyoDTO> listarPorEstudiante(Long idEstudiante) {
        return repositorio.findByEstudiante_Id(idEstudiante)
                .stream()
                .map(n -> new NecesidadApoyoDTO(
                        n.getId(),
                        n.getTipo(),
                        n.getDescripcion(),
                        n.getFecha(),
                        n.getEstudiante().getId(),
                        n.getPrioridad()
                ))
                .collect(Collectors.toList());
    }

    // ✅ Actualizar necesidad (punto 3)
    public NecesidadApoyo actualizarNecesidad(Long id, NecesidadApoyoDTO dto) {
        NecesidadApoyo existente = repositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("❌ Necesidad no encontrada con id: " + id));

        existente.setTipo(dto.getTipo());
        existente.setDescripcion(dto.getDescripcion());
        existente.setFecha(dto.getFecha());
        existente.setPrioridad(dto.getPrioridad());

        // 🔥 Actualizar estudiante correctamente
        Estudiante estudiante = new Estudiante();
        estudiante.setId(dto.getIdEstudiante());
        existente.setEstudiante(estudiante);

        return repositorio.save(existente);
    }

    // ✅ Eliminar necesidad (punto 4)
    public void eliminarNecesidad(Long id) {
        NecesidadApoyo existente = repositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("❌ No se encontró la necesidad con id: " + id));
        repositorio.delete(existente);
    }

    // ✅ Asignar profesional (punto 6)
    public NecesidadApoyo asignarProfesional(Long idNecesidad, Long idProfesional) {
        NecesidadApoyo necesidad = repositorio.findById(idNecesidad)
                .orElseThrow(() -> new RuntimeException("❌ Necesidad no encontrada con id: " + idNecesidad));

        Profesional profesional = profesionalServicio.obtenerPorId(idProfesional)
                .orElseThrow(() -> new RuntimeException("❌ Profesional no encontrado con id: " + idProfesional));

        necesidad.setProfesional(profesional);
        return repositorio.save(necesidad);
    }

    // ✅ Listar por profesional (punto 7)
    public List<NecesidadApoyoDTO> listarPorProfesional(Long idProfesional) {
        return repositorio.findByProfesional_Id(idProfesional)
                .stream()
                .map(n -> new NecesidadApoyoDTO(
                        n.getId(),
                        n.getTipo(),
                        n.getDescripcion(),
                        n.getFecha(),
                        n.getEstudiante().getId(),
                        n.getPrioridad()
                ))
                .collect(Collectors.toList());
    }

    // ✅ Listar por categoría (punto 16)
    public List<NecesidadApoyoDTO> listarPorCategoria(Long idCategoria) {
        return repositorio.findByCategoria_Id(idCategoria)
                .stream()
                .map(n -> new NecesidadApoyoDTO(
                        n.getId(),
                        n.getTipo(),
                        n.getDescripcion(),
                        n.getFecha(),
                        n.getEstudiante().getId(),
                        n.getPrioridad()
                ))
                .collect(Collectors.toList());
    }

    // ✅ Actualizar prioridad (punto 17)
    public NecesidadApoyo actualizarPrioridad(Long id, String prioridad) {
        if (!prioridad.equalsIgnoreCase("ALTA") &&
                !prioridad.equalsIgnoreCase("MEDIA") &&
                !prioridad.equalsIgnoreCase("BAJA")) {
            throw new RuntimeException("❌ Prioridad inválida. Debe ser ALTA, MEDIA o BAJA.");
        }

        NecesidadApoyo necesidad = repositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("❌ No se encontró la necesidad con id: " + id));

        necesidad.setPrioridad(prioridad.toUpperCase());
        return repositorio.save(necesidad);
    }

    // ✅ Actualizar estado (punto18)
    public NecesidadApoyo actualizarEstado(Long id, String estadoStr) {
        NecesidadApoyo necesidad = repositorio.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "❌ No se encontró la necesidad con id: " + id));

        try {
            Estado estado = Estado.valueOf(estadoStr.toUpperCase());
            necesidad.setEstado(estado);
        } catch (IllegalArgumentException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "❌ Estado inválido. Valores permitidos: PENDIENTE, EN_ATENCION, CERRADA");
        }

        return repositorio.save(necesidad);
    }

    // ✅ Reporte de necesidades por tipo (punto19)
    public List<ReporteTipoDTO> generarReportePorTipo() {
        return repositorio.contarNecesidadesPorTipo();
    }


}
