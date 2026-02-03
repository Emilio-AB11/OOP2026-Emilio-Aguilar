package edu.emilio.aguilar.actividad.actividad3.process.metodos;

import java.util.ArrayList;
import java.util.List;

public class FilterIUnder25 {

        static class Empleado {
            private String nombre;
            private double salario;
            private int edad;

            public Empleado(String nombre, double salario, int edad) {
                this.nombre = nombre;
                this.salario = salario;
                this.edad = edad;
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
        }

        public static List<Empleado> filtrarMenores25(List<Empleado> empleados) {

            List<Empleado> menores = new ArrayList<>();

            for (Empleado e : empleados) {
                if (e.getEdad() < 25) {
                    menores.add(e);
                }
            }

            return menores;
        }

        public static void main(String[] args) {

            List<Empleado> empleados = new ArrayList<>();

            empleados.add(new Empleado("Ana", 22000, 22));
            empleados.add(new Empleado("Luis", 30000, 30));
            empleados.add(new Empleado("Carlos", 18000, 24));
            empleados.add(new Empleado("María", 25000, 27));

            List<Empleado> menores = filtrarMenores25(empleados);

            System.out.println("Empleados menores de 25 años:");
            for (Empleado e : menores) {
                System.out.println(e.getNombre() + " - " + e.getEdad());
            }
        }
    }
