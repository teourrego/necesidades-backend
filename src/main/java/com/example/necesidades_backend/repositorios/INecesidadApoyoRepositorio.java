package com.example.necesidades_backend.repositorios;

import com.example.necesidades_backend.modelos.NecesidadApoyo;
import com.example.necesidades_backend.modelos.dto.ReporteTipoDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface INecesidadApoyoRepositorio extends JpaRepository<NecesidadApoyo, Long> {

    @Query("SELECT new com.example.necesidades_backend.modelos.dto.ReporteTipoDTO(n.tipo, COUNT(n)) " +
            "FROM NecesidadApoyo n " +
            "GROUP BY n.tipo")

    List<ReporteTipoDTO> contarNecesidadesPorTipo();

    //  Cambiado para usar la relación correctamente
    List<NecesidadApoyo> findByEstudiante_Id(Long idEstudiante);

    // ✅ Buscar por profesional
    List<NecesidadApoyo> findByProfesional_Id(Long idProfesional);

    // ✅ Buscar por categoría
    List<NecesidadApoyo> findByCategoria_Id(Long idCategoria);

}
