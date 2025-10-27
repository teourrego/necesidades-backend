package com.example.necesidades_backend.repositorios;

import com.example.necesidades_backend.modelos.CategoriaNecesidad;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface ICategoriaNecesidadRepositorio extends JpaRepository<CategoriaNecesidad, Long> {
    Optional<CategoriaNecesidad> findByNombre(String nombre);
}
