package com.example.necesidades_backend.repositorios;

import com.example.necesidades_backend.modelos.NecesidadApoyo;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface INecesidadApoyoRepositorio extends JpaRepository<NecesidadApoyo,Long> {
    List<NecesidadApoyo> findByIdEstudiante(Long idEstudiante);

}