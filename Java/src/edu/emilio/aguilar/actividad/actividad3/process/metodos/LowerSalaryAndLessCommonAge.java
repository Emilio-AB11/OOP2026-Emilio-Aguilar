package edu.emilio.aguilar.actividad.actividad3.process.metodos;

import java.util.ArrayList;
import java.util.List;

public class LowerSalaryAndLessCommonAge {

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


    public static Empleado menorSalarioEdadMenosComun(List<Empleado> empleados) {

        // 1️⃣ Encontrar la edad menos común
        int edadMenosComun = empleados.get(0).getEdad();
        int minRepeticiones = empleados.size();

        for (Empleado e1 : empleados) {
            int contador = 0;

            for (Empleado e2 : empleados) {
                if (e1.getEdad() == e2.getEdad()) {
                    contador++;
                }
            }

            if (contador < minRepeticiones) {
                minRepeticiones = contador;
                edadMenosComun = e1.getEdad();
            }
        }


        Empleado menorSalario = null;

        for (Empleado e : empleados) {
            if (e.getEdad() == edadMenosComun) {
                if (menorSalario == null || e.getSalario() < menorSalario.getSalario()) {
                    menorSalario = e;
                }
            }
        }

        return menorSalario;
    }

    public static void main(String[] args) {

        List<Empleado> empleados = new ArrayList<>();

        empleados.add(new Empleado("Ana", 22000, 25));
        empleados.add(new Empleado("Luis", 30000, 30));
        empleados.add(new Empleado("Carlos", 18000, 25));
        empleados.add(new Empleado("María", 26000, 40));
        empleados.add(new Empleado("Pedro", 15000, 40));
        empleados.add(new Empleado("Sofía", 28000, 30));

        Empleado resultado = menorSalarioEdadMenosComun(empleados);

        System.out.println("Empleado con menor salario y edad menos común:");
        System.out.println("Nombre: " + resultado.getNombre());
        System.out.println("Edad: " + resultado.getEdad());
        System.out.println("Salario: " + resultado.getSalario());
    }
}
