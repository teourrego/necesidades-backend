package com.example.necesidades_backend.modelos;

import jakarta.persistence.*;
import jakarta.validation.constraints.Pattern;
import java.time.LocalDate;
import java.util.List;
import com.example.necesidades_backend.modelos.Estudiante;

@Entity
@Table(name = "necesidades_apoyo")
public class NecesidadApoyo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String tipo;
    private String descripcion;
    private LocalDate fecha;

    // ✅ Relación correcta con Estudiante
    @ManyToOne
    @JoinColumn(name = "id_estudiante", nullable = false)
    private Estudiante estudiante;

    // ✅ Relación con Categoría
    @ManyToOne
    @JoinColumn(name = "id_categoria")
    private CategoriaNecesidad categoria;

    // ✅ Relación con Profesional
    @ManyToOne
    @JoinColumn(name = "id_profesional")
    private Profesional profesional;

    // ✅ Relación con Seguimiento
    @OneToMany(mappedBy = "necesidad", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Seguimiento> seguimientos;

    // ✅ Prioridad
    @Column(nullable = false)
    @Pattern(regexp = "^(Alta|Media|Baja)$", message = "La prioridad debe ser Alta, Media o Baja")
    private String prioridad = "Media";

    // ✅ Estado de la necesidad
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private Estado estado = Estado.PENDIENTE;

    // --- Getters y Setters ---
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }

    public Estudiante getEstudiante() { return estudiante; }
    public void setEstudiante(Estudiante estudiante) { this.estudiante = estudiante; }

    public CategoriaNecesidad getCategoria() { return categoria; }
    public void setCategoria(CategoriaNecesidad categoria) { this.categoria = categoria; }

    public Profesional getProfesional() { return profesional; }
    public void setProfesional(Profesional profesional) { this.profesional = profesional; }

    public List<Seguimiento> getSeguimientos() { return seguimientos; }
    public void setSeguimientos(List<Seguimiento> seguimientos) { this.seguimientos = seguimientos; }

    public String getPrioridad() { return prioridad; }
    public void setPrioridad(String prioridad) { this.prioridad = prioridad; }

    public Estado getEstado() { return estado; }
    public void setEstado(Estado estado) { this.estado = estado; }
}
