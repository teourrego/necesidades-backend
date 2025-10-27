package com.example.necesidades_backend.modelos;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "estudiantes")
public class Estudiante {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String apellido;
    private String documento;
    private String grado;
    private String correo;

    // Relación bidireccional con NecesidadApoyo
    @OneToMany(mappedBy = "estudiante", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<NecesidadApoyo> necesidadesApoyo;

    // --- Constructores ---
    public Estudiante() {}

    public Estudiante(Long id, String nombre, String apellido, String documento, String grado, String correo) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.documento = documento;
        this.grado = grado;
        this.correo = correo;
    }

    // --- Getters y Setters ---
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }

    public String getDocumento() { return documento; }
    public void setDocumento(String documento) { this.documento = documento; }

    public String getGrado() { return grado; }
    public void setGrado(String grado) { this.grado = grado; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    public List<NecesidadApoyo> getNecesidadesApoyo() { return necesidadesApoyo; }
    public void setNecesidadesApoyo(List<NecesidadApoyo> necesidadesApoyo) { this.necesidadesApoyo = necesidadesApoyo; }
}
