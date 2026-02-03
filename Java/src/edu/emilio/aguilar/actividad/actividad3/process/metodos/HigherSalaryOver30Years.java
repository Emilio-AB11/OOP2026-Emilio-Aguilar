package edu.emilio.aguilar.actividad.actividad3.process.metodos;

import java.util.ArrayList;
import java.util.List;

public class HigherSalaryOver30Years {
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


    public static Empleado mayorSalarioMayor30(List<Empleado> empleados) {

        Empleado mayor = null;

        for (Empleado e : empleados) {
            if (e.getEdad() > 30) {
                if (mayor == null || e.getSalario() > mayor.getSalario()) {
                    mayor = e;
                }
            }
        }

        return mayor; // puede ser null si nadie cumple
    }

    public static void main(String[] args) {

        List<Empleado> empleados = new ArrayList<>();

        empleados.add(new Empleado("Ana", 22000, 25));
        empleados.add(new Empleado("Luis", 30000, 35));
        empleados.add(new Empleado("Carlos", 28000, 40));
        empleados.add(new Empleado("María", 26000, 29));

        Empleado resultado = mayorSalarioMayor30(empleados);

        if (resultado != null) {
            System.out.println("Empleado con mayor salario y más de 30 años:");
            System.out.println("Nombre: " + resultado.getNombre());
            System.out.println("Salario: " + resultado.getSalario());
            System.out.println("Edad: " + resultado.getEdad());
        } else {
            System.out.println("No hay empleados mayores de 30 años.");
        }
    }
}

