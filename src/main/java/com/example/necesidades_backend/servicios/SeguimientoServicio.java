package com.example.necesidades_backend.servicios;

import com.example.necesidades_backend.modelos.Seguimiento;
import com.example.necesidades_backend.modelos.NecesidadApoyo;
import com.example.necesidades_backend.modelos.dto.NecesidadResumenDTO;
import com.example.necesidades_backend.modelos.dto.SeguimientoDTO;
import com.example.necesidades_backend.repositorios.ISeguimientoRepositorio;
import com.example.necesidades_backend.repositorios.INecesidadApoyoRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SeguimientoServicio {

    @Autowired
    private ISeguimientoRepositorio seguimientoRepositorio;

    @Autowired
    private INecesidadApoyoRepositorio necesidadRepositorio;

    public Seguimiento registrarSeguimiento(SeguimientoDTO dto) {
        NecesidadApoyo necesidad = necesidadRepositorio.findById(dto.getIdNecesidad())
                .orElseThrow(() -> new RuntimeException("❌ Necesidad no encontrada con id: " + dto.getIdNecesidad()));

        Seguimiento nuevo = new Seguimiento();
        nuevo.setDescripcion(dto.getDescripcion());
        nuevo.setEstado(dto.getEstado());
        nuevo.setNecesidad(necesidad);
        nuevo.setFecha(dto.getFecha() != null ? dto.getFecha() : java.time.LocalDate.now());

        return seguimientoRepositorio.save(nuevo);
    }

    public List<SeguimientoDTO> listarPorNecesidad(Long idNecesidad) {
        List<Seguimiento> lista = seguimientoRepositorio.findByNecesidadIdOrderByFechaAsc(idNecesidad);

        return lista.stream().map(seg -> {
            SeguimientoDTO dto = new SeguimientoDTO();
            dto.setId(seg.getId());
            dto.setFecha(seg.getFecha());
            dto.setDescripcion(seg.getDescripcion());
            dto.setEstado(seg.getEstado());
            dto.setIdNecesidad(seg.getNecesidad() != null ? seg.getNecesidad().getId() : null);


            // Incluir datos de la necesidad asociada

            if (seg.getNecesidad() != null) {
                NecesidadResumenDTO necesidadDTO = new NecesidadResumenDTO();
                necesidadDTO.setId(seg.getNecesidad().getId());
                necesidadDTO.setTipo(seg.getNecesidad().getTipo());
                necesidadDTO.setDescripcion(seg.getNecesidad().getDescripcion());
                dto.setNecesidad(necesidadDTO);
            }

            return dto;
        }).toList();
    }




}
