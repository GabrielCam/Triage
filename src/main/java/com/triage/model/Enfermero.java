package com.triage.model;

import jakarta.persistence.Entity;

import java.time.LocalDate;

@Entity
public class Enfermero extends Persona {

    private String matricula;

    public Enfermero() {
    }

    public Enfermero(String cuil, String dni, String nombre, String apellido, LocalDate fechaNacimiento, String telefono, String direccion, String localidad, String provincia, String pais, String matricula) {
        super(cuil, dni, nombre, apellido, fechaNacimiento, telefono, direccion, localidad, provincia, pais);
        this.matricula = matricula;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }
}
