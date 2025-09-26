package com.triage.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Table(name = "paciente")
@Data
public class Paciente extends Persona {

    @ManyToOne
    @JoinColumn(name = "obra_social_id", nullable = true) // un paciente puede no tener obra social
    private ObraSocial obraSocial;

    @Column(nullable = true)
    private String numeroAfiliado;

    private boolean provisorio; // true si se registró sin todos los datos completos

    public Paciente() {
        super();
    }

    public Paciente(String cuil, String dni, String nombre, String apellido,
                    LocalDate fechaNacimiento, String telefono,
                    String direccion, String localidad, String provincia, String pais,
                    ObraSocial obraSocial, String numeroAfiliado, boolean provisorio) {
        super(cuil, dni, nombre, apellido, fechaNacimiento, telefono, direccion, localidad, provincia, pais);
        this.obraSocial = obraSocial;
        this.numeroAfiliado = numeroAfiliado;
        this.provisorio = provisorio;
    }

    public ObraSocial getObraSocial() {
        return obraSocial;
    }

    public void setObraSocial(ObraSocial obraSocial) {
        this.obraSocial = obraSocial;
    }

    public String getNumeroAfiliado() {
        return numeroAfiliado;
    }

    public void setNumeroAfiliado(String numeroAfiliado) {
        this.numeroAfiliado = numeroAfiliado;
    }

    public boolean isProvisorio() {
        return provisorio;
    }

    public void setProvisorio(boolean provisorio) {
        this.provisorio = provisorio;
    }

}
