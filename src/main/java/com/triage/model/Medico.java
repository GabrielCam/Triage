package com.triage.model;

import jakarta.persistence.Entity;

import java.time.LocalDate;

@Entity
public class Medico extends Persona{

    private String matricula;
    private String especialdad;

    public Medico() {
    }

    public Medico(String cuil, String dni, String nombre, String apellido, LocalDate fechaNacimiento, String telefono, String direccion, String localidad, String provincia, String pais, String matricula, String especialdad) {
        super(cuil, dni, nombre, apellido, fechaNacimiento, telefono, direccion, localidad, provincia, pais);
        this.matricula = matricula;
        this.especialdad = especialdad;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getEspecialdad() {
        return especialdad;
    }

    public void setEspecialdad(String especialdad) {
        this.especialdad = especialdad;
    }
}
