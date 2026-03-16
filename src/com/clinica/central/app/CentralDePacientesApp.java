package com.clinica.central.app;

import com.clinica.central.model.Patient;
import com.clinica.central.service.PatientService;

import java.util.List;
import java.util.Scanner;

public class CentralDePacientesApp {
    private static final Scanner sc = new Scanner(System.in);
    private static final PatientService service = new PatientService();

    public static void main(String[] args) {
        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero("Seleccione opción: ");
            switch (opcion) {
                case 1 -> registrar();
                case 2 -> buscar();
                case 3 -> actualizar();
                case 4 -> eliminar();
                case 5 -> listar();
                case 0 -> System.out.println("Saliendo...");
                default -> System.out.println("Opción inválida");
            }
            System.out.println();
        } while (opcion != 0);
    }

    private static void mostrarMenu() {
        System.out.println("=== Central de Pacientes ===");
        System.out.println("1. Registrar paciente");
        System.out.println("2. Buscar por ID");
        System.out.println("3. Actualizar paciente");
        System.out.println("4. Eliminar por ID");
        System.out.println("5. Listar todos");
        System.out.println("0. Salir");
    }

    private static void registrar() {
        String id = leerTexto("ID: ");
        String nombre = leerTexto("Nombre: ");
        int edad = leerEntero("Edad: ");
        String clinica = leerTexto("Clínica: ");
        try {
            service.registrarPaciente(new Patient(id, nombre, edad, clinica));
            System.out.println("Paciente registrado.");
        } catch (IllegalArgumentException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }

    private static void buscar() {
        String id = leerTexto("ID a buscar: ");
        Patient p = service.buscarPorId(id);
        if (p == null) System.out.println("No se encontró paciente con ese ID.");
        else System.out.println(p);
    }

    private static void actualizar() {
        String id = leerTexto("ID a actualizar: ");
        if (service.buscarPorId(id) == null) {
            System.out.println("No existe paciente con ese ID.");
            return;
        }
        String nombre = leerTextoOpcional("Nuevo nombre (ENTER para omitir): ");
        Integer edad = leerEnteroOpcional("Nueva edad (ENTER para omitir): ");
        String clinica = leerTextoOpcional("Nueva clínica (ENTER para omitir): ");

        boolean ok = service.actualizarPaciente(id, nombre, edad, clinica);
        System.out.println(ok ? "Paciente actualizado." : "No fue posible actualizar.");
    }

    private static void eliminar() {
        String id = leerTexto("ID a eliminar: ");
        boolean ok = service.eliminarPorId(id);
        System.out.println(ok ? "Paciente eliminado." : "No se encontró paciente con ese ID.");
    }

    private static void listar() {
        List<Patient> todos = service.listarTodos();
        if (todos.isEmpty()) {
            System.out.println("No hay pacientes registrados.");
            return;
        }
        System.out.println("Listado de pacientes:");
        todos.forEach(System.out::println);
        System.out.println("Total: " + todos.size());
    }

    // Utilidades de entrada
    private static String leerTexto(String prompt) {
        System.out.print(prompt);
        String s = sc.nextLine();
        while (s == null || s.isBlank()) {
            System.out.print("Valor requerido. " + prompt);
            s = sc.nextLine();
        }
        return s.trim();
    }

    private static String leerTextoOpcional(String prompt) {
        System.out.print(prompt);
        String s = sc.nextLine();
        return (s == null || s.isBlank()) ? null : s.trim();
    }

    private static int leerEntero(String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = sc.nextLine();
            try {
                return Integer.parseInt(s.trim());
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un número válido.");
            }
        }
    }

    private static Integer leerEnteroOpcional(String prompt) {
        System.out.print(prompt);
        String s = sc.nextLine();
        if (s == null || s.isBlank()) return null;
        try {
            return Integer.parseInt(s.trim());
        } catch (NumberFormatException e) {
            System.out.println("Valor inválido. Se omite el cambio.");
            return null;
        }
    }
}