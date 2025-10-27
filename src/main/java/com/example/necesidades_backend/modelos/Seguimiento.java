package com.example.necesidades_backend.modelos;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDate;

@Entity
@Table(name = "seguimientos")
public class Seguimiento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate fecha = LocalDate.now();

    @NotBlank
    private String descripcion;

    @NotBlank
    private String estado; // Ejemplo: "En proceso", "Finalizado", etc.


    // Relación con NecesidadApoyo

    @ManyToOne
    @JoinColumn(name = "id_necesidad")
    private NecesidadApoyo necesidad;


    // Getters y setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public NecesidadApoyo getNecesidad() {
        return necesidad;
    }

    public void setNecesidad(NecesidadApoyo necesidad) {
        this.necesidad = necesidad;
    }
}
