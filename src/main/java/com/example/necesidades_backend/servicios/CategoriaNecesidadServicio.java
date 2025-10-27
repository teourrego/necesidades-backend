package com.example.necesidades_backend.servicios;

import com.example.necesidades_backend.modelos.CategoriaNecesidad;
import com.example.necesidades_backend.modelos.dto.CategoriaNecesidadDTO;
import com.example.necesidades_backend.repositorios.ICategoriaNecesidadRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CategoriaNecesidadServicio {

    @Autowired
    private ICategoriaNecesidadRepositorio repositorio;

    public CategoriaNecesidad registrarCategoria(CategoriaNecesidadDTO dto) {
        // Validar que no exista una categoría con el mismo nombre
        repositorio.findByNombre(dto.getNombre()).ifPresent(c -> {
            throw new RuntimeException("⚠️ Ya existe una categoría con ese nombre.");
        });

        CategoriaNecesidad nueva = new CategoriaNecesidad();
        nueva.setNombre(dto.getNombre());
        return repositorio.save(nueva);
    }
}
