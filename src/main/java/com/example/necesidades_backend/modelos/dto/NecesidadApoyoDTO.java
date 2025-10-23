package com.example.necesidades_backend.modelos.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public class NecesidadApoyoDTO {

    private Long id; //  Campo adicional para identificar la necesidad

    @NotBlank(message = "El tipo de necesidad no puede estar vacío")
    private String tipo;

    @NotBlank(message = "La descripción no puede estar vacía")
    private String descripcion;

    @NotNull(message = "Debe asociar un estudiante")
    private Long idEstudiante;

    private LocalDate fecha = LocalDate.now();

    //  Constructor vacío (obligatorio para Spring)
    public NecesidadApoyoDTO() {
    }

    //  Constructor completo (ahora asigna los valores correctamente)
    public NecesidadApoyoDTO(Long id, String tipo, String descripcion, LocalDate fecha, Long idEstudiante) {
        this.id = id;
        this.tipo = tipo;
        this.descripcion = descripcion;
        this.fecha = fecha;
        this.idEstudiante = idEstudiante;
    }

    //  Getters y Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Long getIdEstudiante() {
        return idEstudiante;
    }

    public void setIdEstudiante(Long idEstudiante) {
        this.idEstudiante = idEstudiante;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }
}