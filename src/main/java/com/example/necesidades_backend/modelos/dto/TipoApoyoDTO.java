package com.example.necesidades_backend.modelos.dto;

import jakarta.validation.constraints.NotBlank;

public class TipoApoyoDTO {

    @NotBlank
    private String nombre;

    private String descripcion;


    // Getters and Setters

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion() {
        this.descripcion = descripcion;
    }

}
    