package edu.emilio.aguilar.actividad.actividad3.process.metodos;

import java.util.ArrayList;
import java.util.List;

public class SystemsDepartment {

    static class Empleado {
        private String nombre;
        private double salario;
        private int edad;
        private String departamento;

        public Empleado(String nombre, double salario, int edad, String departamento) {
            this.nombre = nombre;
            this.salario = salario;
            this.edad = edad;
            this.departamento = departamento;
        }

        public String getNombre() {
            return nombre;
        }

        public double getSalario() {
            return salario;
        }

        public int getEdad() {
            return edad;
        }

        public String getDepartamento() {
            return departamento;
        }
    }


    public static int contarEmpleadosSistemas(List<Empleado> empleados) {

        int contador = 0;

        for (Empleado e : empleados) {
            if (e.getDepartamento().equalsIgnoreCase("sistemas")) {
                contador++;
            }
        }

        return contador;
    }

    public static void main(String[] args) {

        List<Empleado> empleados = new ArrayList<>();

        empleados.add(new Empleado("Ana", 22000, 22, "Sistemas"));
        empleados.add(new Empleado("Luis", 30000, 30, "Ventas"));
        empleados.add(new Empleado("Carlos", 18000, 24, "Sistemas"));
        empleados.add(new Empleado("María", 25000, 27, "RH"));

        int totalSistemas = contarEmpleadosSistemas(empleados);

        System.out.println("Empleados del departamento de sistemas: " + totalSistemas);
    }
}
