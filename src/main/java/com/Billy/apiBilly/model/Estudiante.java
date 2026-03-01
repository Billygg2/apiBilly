package com.Billy.apiBilly.model;

import jakarta.persistence.*;

@Entity
@Table(name = "estudiantes")
public class Estudiante {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    @Column(nullable = false)
    private String apellido;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = false)
    private String carrera;

    @Column(nullable = false)
    private Integer semestre;

    private Double promedio;

    // ── Constructores ─────────────────────
    public Estudiante() {}

    public Estudiante(String nombre, String apellido, String email,
                      String carrera, Integer semestre, Double promedio) {
        this.nombre   = nombre;
        this.apellido = apellido;
        this.email    = email;
        this.carrera  = carrera;
        this.semestre = semestre;
        this.promedio = promedio;
    }

    // ── Getters y Setters ─────────────────
    public Long getId()                    { return id; }
    public void setId(Long id)             { this.id = id; }

    public String getNombre()              { return nombre; }
    public void setNombre(String nombre)   { this.nombre = nombre; }

    public String getApellido()            { return apellido; }
    public void setApellido(String a)      { this.apellido = a; }

    public String getEmail()               { return email; }
    public void setEmail(String email)     { this.email = email; }

    public String getCarrera()             { return carrera; }
    public void setCarrera(String carrera) { this.carrera = carrera; }

    public Integer getSemestre()           { return semestre; }
    public void setSemestre(Integer s)     { this.semestre = s; }

    public Double getPromedio()            { return promedio; }
    public void setPromedio(Double p)      { this.promedio = p; }
}
