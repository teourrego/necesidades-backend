package com.example.necesidades_backend.repositorios;

import com.example.necesidades_backend.modelos.Profesional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IProfesionalRepositorio extends JpaRepository<Profesional, Long> {
}
