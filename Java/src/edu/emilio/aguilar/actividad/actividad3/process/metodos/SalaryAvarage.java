    package edu.emilio.aguilar.actividad.actividad3.process.metodos;

    import java.util.ArrayList;
    import java.util.List;

    public class SalaryAvarage {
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

        public static double promedioSalario(List<Empleado> empleados) {

            double sumaSalarios = 0;

            for (Empleado e : empleados) {
                sumaSalarios += e.getSalario();
            }

            return sumaSalarios / empleados.size();
        }

        public static void main(String[] args) {

            List<Empleado> empleados = new ArrayList<>();

            empleados.add(new Empleado("Ana", 12000, 25));
            empleados.add(new Empleado("Luis", 18000, 30));
            empleados.add(new Empleado("Carlos", 15000, 28));

            double promedio = promedioSalario(empleados);

            System.out.println("Promedio de salario: " + promedio);
        }
    }

