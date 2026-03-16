package com.clinica.central.model;

import java.util.Objects;

public class Patient {
    private final String id;     // identificador único
    private String nombre;
    private int edad;
    private String clinica;

    public Patient(String id, String nombre, int edad, String clinica) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("ID no puede ser vacío");
        if (nombre == null || nombre.isBlank()) throw new IllegalArgumentException("Nombre no puede ser vacío");
        if (edad < 0) throw new IllegalArgumentException("Edad inválida");
        if (clinica == null || clinica.isBlank()) throw new IllegalArgumentException("Clínica no puede ser vacía");
        this.id = id.trim();
        this.nombre = nombre.trim();
        this.edad = edad;
        this.clinica = clinica.trim();
    }

    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public int getEdad() { return edad; }
    public String getClinica() { return clinica; }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) throw new IllegalArgumentException("Nombre no puede ser vacío");
        this.nombre = nombre.trim();
    }

    public void setEdad(int edad) {
        if (edad < 0) throw new IllegalArgumentException("Edad inválida");
        this.edad = edad;
    }

    public void setClinica(String clinica) {
        if (clinica == null || clinica.isBlank()) throw new IllegalArgumentException("Clínica no puede ser vacía");
        this.clinica = clinica.trim();
    }

    @Override
    public String toString() {
        return "Patient{id='" + id + "', nombre='" + nombre + "', edad=" + edad + ", clinica='" + clinica + "'}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Patient)) return false;
        Patient patient = (Patient) o;
        return id.equals(patient.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}