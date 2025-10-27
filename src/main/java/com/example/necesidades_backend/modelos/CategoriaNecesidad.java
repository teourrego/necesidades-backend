package com.example.necesidades_backend.modelos;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.util.List;

@Entity
@Table(name = "categorias_necesidad", uniqueConstraints = {
        @UniqueConstraint(columnNames = "nombre")
})
public class CategoriaNecesidad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false, unique = true)
    private String nombre;

    // 🆕 Relación inversa: una categoría puede tener muchas necesidades
    @OneToMany(mappedBy = "categoria", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<NecesidadApoyo> necesidades;

    // --- Getters y Setters ---
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public List<NecesidadApoyo> getNecesidades() {
        return necesidades;
    }
    public void setNecesidades(List<NecesidadApoyo> necesidades) {
        this.necesidades = necesidades;
    }
}

