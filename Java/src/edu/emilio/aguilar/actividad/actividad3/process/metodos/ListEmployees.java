package edu.emilio.aguilar.actividad.actividad3.process.metodos;

import java.util.ArrayList;
import java.util.List;

public class ListEmployees {
    static class Empleado {
        private String nombre;
        private double salario;

        public Empleado(String nombre, double salario) {
            this.nombre = nombre;
            this.salario = salario;
        }

        public double getSalario() {
            return salario;
        }

        public String getNombre() {
            return nombre;
        }
    }

    public static Empleado empleadoConMayorSalario(List<Empleado> empleados) {

        Empleado mayor = empleados.get(0);

        for (Empleado e : empleados) {
            if (e.getSalario() > mayor.getSalario()) {
                mayor = e;
            }
        }

        return mayor;
    }

    public static void main(String[] args) {

        List<Empleado> empleados = new ArrayList<>();

        empleados.add(new Empleado("Ana", 12000));
        empleados.add(new Empleado("Luis", 18000));
        empleados.add(new Empleado("Carlos", 15000));

        Empleado mayor = empleadoConMayorSalario(empleados);

        System.out.println("Empleado con mayor salario:");
        System.out.println("Nombre: " + mayor.getNombre());
        System.out.println("Salario: " + mayor.getSalario());
    }
}