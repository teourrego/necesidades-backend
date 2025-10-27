package com.example.necesidades_backend.repositorios;

import com.example.necesidades_backend.modelos.Seguimiento;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ISeguimientoRepositorio extends JpaRepository<Seguimiento, Long> {
    List<Seguimiento> findByNecesidadId(Long idNecesidad);
    List<Seguimiento> findByNecesidadIdOrderByFechaAsc(Long idNecesidad);

}
