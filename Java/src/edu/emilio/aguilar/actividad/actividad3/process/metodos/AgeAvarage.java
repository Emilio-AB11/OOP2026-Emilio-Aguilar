package edu.emilio.aguilar.actividad.actividad3.process.metodos;

import java.util.ArrayList;
import java.util.List;

public class AgeAvarage {

    public static class Empleado {
        private String nombre;
        private double salario;
        private int edad;

        public Empleado(String nombre, double salario, int edad) {
            this.nombre = nombre;
            this.salario = salario;
            this.edad = edad;
        }

        public double getSalario() {
            return salario;
        }

        public String getNombre() {
            return nombre;
        }

        public int getEdad() {
            return edad;
        }
    }

    public static double promedioEdad(List<Empleado> empleados) {
        int sumaEdades = 0;

        for (Empleado e : empleados) {
            sumaEdades += e.getEdad();
        }

        return (double) sumaEdades / empleados.size();
    }

    public static void main(String[] args) {
        List<Empleado> empleados = new ArrayList<>();

        empleados.add(new Empleado("Ana", 12000, 25));
        empleados.add(new Empleado("Luis", 18000, 30));
        empleados.add(new Empleado("Carlos", 15000, 25));

        double promedio = promedioEdad(empleados);
        System.out.println("Promedio de edad: " + promedio);
    }
}