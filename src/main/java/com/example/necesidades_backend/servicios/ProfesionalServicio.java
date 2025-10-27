package com.example.necesidades_backend.servicios;

import com.example.necesidades_backend.modelos.Profesional;
import com.example.necesidades_backend.modelos.dto.ProfesionalDTO;
import com.example.necesidades_backend.repositorios.INecesidadApoyoRepositorio;
import com.example.necesidades_backend.repositorios.IProfesionalRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProfesionalServicio {

    @Autowired
    private IProfesionalRepositorio repositorio;

    @Autowired
    private INecesidadApoyoRepositorio necesidadRepositorio;

    // Nuevo metodo para obtener un profesional por id
    public Optional<Profesional> obtenerPorId(Long id) {
        return repositorio.findById(id);
    }

    public Profesional registrarProfesional(ProfesionalDTO dto) {
        Profesional p = new Profesional();
        p.setNombre(dto.getNombre());
        p.setArea(dto.getArea());
        p.setContacto(dto.getContacto());
        return repositorio.save(p);
    }

    public List<Profesional> listarProfesionales() {
        return repositorio.findAll();
    }

    public Profesional actualizarProfesional(Long id, ProfesionalDTO dto) {
        Profesional existente = repositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("❌ Profesional no encontrado con id: " + id));

        // Actualizar solo los campos enviados
        existente.setNombre(dto.getNombre());
        existente.setArea(dto.getArea());
        existente.setContacto(dto.getContacto());

        return repositorio.save(existente);
    }

    public void eliminarProfesional(Long id) {
        // Buscar profesional
        Profesional profesional = repositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("❌ Profesional no encontrado con id: " + id));

        // ✅ Verificar si tiene necesidades asignadas
        long cantidadNecesidades = necesidadRepositorio.findByProfesional_Id(id).size();
        if (cantidadNecesidades > 0) {
            throw new RuntimeException("⚠️ No se puede eliminar el profesional, tiene necesidades asignadas.");
        }

        // ✅ Eliminar el profesional
        repositorio.delete(profesional);

    }
}

