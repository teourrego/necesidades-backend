package com.example.necesidades_backend.modelos.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public class SeguimientoDTO {

    private Long id;
    private LocalDate fecha;

    @NotBlank
    private String descripcion;

    @NotBlank
    private String estado;

    @NotNull
    private Long idNecesidad;

    private NecesidadResumenDTO necesidad;    // Campo para incluir info de la necesidad

    public SeguimientoDTO() {}

    public SeguimientoDTO(Long id, LocalDate fecha, String descripcion, String estado, Long idNecesidad) {
        this.id = id;
        this.fecha = fecha;
        this.descripcion = descripcion;
        this.estado = estado;
        this.idNecesidad = idNecesidad;
    }

    // --- Getters y Setters ---

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public Long getIdNecesidad() { return idNecesidad; }
    public void setIdNecesidad(Long idNecesidad) { this.idNecesidad = idNecesidad; }

    public NecesidadResumenDTO getNecesidad() { return necesidad; }
    public void setNecesidad(NecesidadResumenDTO necesidad) { this.necesidad = necesidad; }
}
