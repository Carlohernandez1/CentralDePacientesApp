package com.clinica.central.service;

import com.clinica.central.model.Patient;
import com.clinica.central.model.SinglyLinkedList;

import java.util.ArrayList;
import java.util.List;

public class PatientService {

    private final SinglyLinkedList<Patient> pacientes = new SinglyLinkedList<>();

    // Inserta al final (política de cola simple)
    public void registrarPaciente(Patient p) {
        if (p == null) throw new IllegalArgumentException("Paciente no puede ser null");
        // Evitar duplicados por ID
        if (buscarPorId(p.getId()) != null) {
            throw new IllegalArgumentException("Ya existe un paciente con el ID: " + p.getId());
        }
        pacientes.addLast(p);
    }

    public Patient buscarPorId(String id) {
        if (id == null || id.isBlank()) return null;
        return pacientes.findFirst(p -> p.getId().equals(id));
    }

    public boolean eliminarPorId(String id) {
        if (id == null || id.isBlank()) return false;
        return pacientes.removeFirstMatch(p -> p.getId().equals(id));
    }

    public boolean actualizarPaciente(String id, String nuevoNombre, Integer nuevaEdad, String nuevaClinica) {
        Patient p = buscarPorId(id);
        if (p == null) return false;
        if (nuevoNombre != null && !nuevoNombre.isBlank()) p.setNombre(nuevoNombre);
        if (nuevaEdad != null) p.setEdad(nuevaEdad);
        if (nuevaClinica != null && !nuevaClinica.isBlank()) p.setClinica(nuevaClinica);
        return true;
    }

    public List<Patient> listarTodos() {
        List<Patient> out = new ArrayList<>();
        for (Patient p : pacientes) out.add(p);
        return out;
    }

    public int totalPacientes() {
        return listarTodos().size();
    }
}