package com.example.ejercicios_ms.ejerciciosStreams;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import com.example.ejercicios_ms.entities.Empleado;

public class EjerciciosConStreams {
    public List<Empleado> empleadosList = List.of(
        new Empleado(1, "Lucas", "Desarrollador", 3000),
        new Empleado(2, "Toby", "Diseñador", 2800),
        new Empleado(3, "Leonel", "Desarrollador", 4000),
        new Empleado(4, "Ana", "Product Owner", 4500),
        new Empleado(5, "Carlos", "QA Tester", 2500),
        new Empleado(6, "María", "Desarrollador", 3500),
        new Empleado(7, "Mateo", "DevOps Engineer", 4200),
        new Empleado(8, "Sofía", "Scrum Master", 3800),
        new Empleado(9, "lucas", "Arquitecto", 5500),
        new Empleado(10, "Laura", "Diseñador", 2900)
    );

    public void convertirListaMayusculasClasico(List<String> namesList) {
        System.out.println("Names before: " + namesList);

        List<String> nombresMayusculas = new ArrayList<String>();

        for(String nombre : namesList) {
            nombresMayusculas.add(nombre.toUpperCase());
        }

        System.out.println("Names Laterr: " + nombresMayusculas);
    }

    public void convertirListaMayusculasModerna(List<String> namesList) {
        System.out.println("Names before: " + namesList);

        List<String> nombresMayusculas = new ArrayList<String>();

        nombresMayusculas = namesList.stream()
            .map(String::toUpperCase)
            .toList();

        //Forma antigua
        // nombresMayusculas = namesList.stream()
        //     .map((nombre) -> nombre.toUpperCase())
        //     .toList();

        System.out.println("Names Laterr: " + nombresMayusculas);
    }

    public void filtrarNombres(List<String> namesList) {
        List<String> nombresFiltrados = new ArrayList<String>();

        nombresFiltrados = namesList.stream()
            .filter(nombre -> nombre.toLowerCase().equals("lucas") || nombre.toLowerCase().equals("toby"))
            .toList();

        System.out.println("Nombres filtrados: " + nombresFiltrados);
    }

    public void filtrarNombresEmpleados() {
        // List<String> nombresFiltrados = empleadosList.stream()
        //     .map(empleado -> empleado.getNombre())
        //     .filter(nombre -> {nombre.toLowerCase().equals("lucas")} || nombre.toLowerCase().equals("toby"))
        //     .toList();

        List<Empleado> empleadosFiltrados = empleadosList.stream()
            // Filtramos usando el getter, pero dejamos pasar al objeto COMPLETO si cumple la condición
            .filter(emp -> emp.getNombre().equalsIgnoreCase("lucas") || emp.getNombre().equalsIgnoreCase("toby"))
            .toList();

        empleadosFiltrados.forEach(System.out::println);

        System.out.println("Objetos Nombres filtrados: " + empleadosFiltrados);
    }

    // Retornar empleados por salario
    public void listaEmpleadosPorSueldo() {
        List<String> empladosSeleccionados = empleadosList.stream()
            .filter(emp -> emp.getSalario() >= 4000)
            .map(emp -> emp.getNombre().toUpperCase())
            .toList();

        System.out.println("Salario Empleados: " + empladosSeleccionados);
    }

    // Ordenar empleados por salario
    public void ordernarEmpleadosPorSueldo() {
        List<String> empladosOrdenados = empleadosList.stream()
            .sorted(Comparator.comparing(Empleado::getSalario).reversed())
            .map(emp -> emp.getNombre() + " - $" + emp.getSalario())
            .toList();

        empladosOrdenados.forEach(System.out::println);
        // System.out.println("Empleados Ordenados: " + empladosOrdenados);
    }
}
