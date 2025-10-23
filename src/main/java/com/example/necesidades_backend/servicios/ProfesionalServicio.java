package com.example.necesidades_backend.servicios;

import com.example.necesidades_backend.modelos.Profesional;
import com.example.necesidades_backend.modelos.dto.ProfesionalDTO;
import com.example.necesidades_backend.repositorios.IProfesionalRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProfesionalServicio {

    @Autowired
    private IProfesionalRepositorio repositorio;

    //  Nuevo metodo para obtener un profesional por id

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


}
