package edu.emilio.aguilar.actividad.actividad3.process.metodos;

import java.util.ArrayList;
import java.util.List;

public class AverageAgeOfEmployeesEarningOver25 {
    static class Empleado {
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

    public static double promedioEdadSalarioMayor25K(List<Empleado> empleados) {

        int sumaEdades = 0;
        int contador = 0;

        for (Empleado e : empleados) {
            if (e.getSalario() > 25000) {
                sumaEdades += e.getEdad();
                contador++;
            }
        }
        if (contador == 0) {
            return 0;
        }

        return (double) sumaEdades / contador;
    }

    public static void main(String[] args) {

        List<Empleado> empleados = new ArrayList<>();

        empleados.add(new Empleado("Ana", 22000, 25));
        empleados.add(new Empleado("Luis", 30000, 30));
        empleados.add(new Empleado("Carlos", 28000, 35));
        empleados.add(new Empleado("María", 20000, 40));

        double promedio = promedioEdadSalarioMayor25K(empleados);

        System.out.println("Promedio de edad (salario > 25K): " + promedio);
    }
}
