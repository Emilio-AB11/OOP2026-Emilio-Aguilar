package edu.emilio.aguilar.actividad.actividad3.process.metodos;

import java.util.ArrayList;
import java.util.List;

public class AgeListeEmployees {
    static class Empleado {
        private String nombre;
        private double salario;
        private int edad; // ← NUEVO (indispensable)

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

    public static int edadMasComun(List<Empleado> empleados) {

        int edadMasComun = empleados.get(0).getEdad();
        int maxRepeticiones = 0;

        for (Empleado e1 : empleados) {
            int contador = 0;

            for (Empleado e2 : empleados) {
                if (e1.getEdad() == e2.getEdad()) {
                    contador++;
                }
            }

            if (contador > maxRepeticiones) {
                maxRepeticiones = contador;
                edadMasComun = e1.getEdad();
            }
        }

        return edadMasComun;
    }

    public static void main(String[] args) {

        List<Empleado> empleados = new ArrayList<>();

        empleados.add(new Empleado("Ana", 12000, 25));
        empleados.add(new Empleado("Luis", 18000, 30));
        empleados.add(new Empleado("Carlos", 15000, 25));
        empleados.add(new Empleado("María", 14000, 30));
        empleados.add(new Empleado("Pedro", 16000, 25));

        int edadComun = edadMasComun(empleados);

        System.out.println("La edad más común es: " + edadComun);
    }
}

