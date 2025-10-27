package com.example.necesidades_backend.modelos;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import java.util.List;

@Entity
@Table(name = "profesionales")
public class Profesional {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String nombre;

    @NotBlank
    private String area;

    @Email
    private String contacto; // Correo o Teléfono

    // Relación inversa con NecesidadApoyo (1 profesional puede tener varias necesidades)
    @OneToMany(mappedBy = "profesional", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<NecesidadApoyo> necesidadesApoyo;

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

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public String getContacto() {
        return contacto;
    }

    public void setContacto(String contacto) {
        this.contacto = contacto;
    }

    public List<NecesidadApoyo> getNecesidadesApoyo() {
        return necesidadesApoyo;
    }

    public void setNecesidadesApoyo(List<NecesidadApoyo> necesidadesApoyo) {
        this.necesidadesApoyo = necesidadesApoyo;
    }
}

