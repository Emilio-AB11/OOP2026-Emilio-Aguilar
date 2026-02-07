package edu.emilio.aguilar.actividad.Actividad2CalduladoraUpdate.ui;

import edu.emilio.aguilar.actividad.Actividad2CalduladoraUpdate.Process.Calculadora;

import java.util.Scanner;

public class Cli {

    private final Scanner sc;
    private final Calculadora calc;

    public Cli() {
        this.sc = new Scanner(System.in);
        this.calc = new Calculadora();
    }

    public void start() {
        int op;

        do {
            menu();
            System.out.print("Opción: ");
            op = leerEntero();

            try {
                switch (op) {
                    case 1 -> operarDosNumeros("Suma", calc::sumar);
                    case 2 -> operarDosNumeros("Resta", calc::restar);
                    case 3 -> operarDosNumeros("Multiplicación", calc::multiplicar);
                    case 4 -> operarDosNumeros("División", calc::dividir);
                    case 5 -> operarDosNumeros("Módulo", calc::modulo);

                    case 6 -> {
                        System.out.print("Base: ");
                        double base = leerDouble();
                        System.out.print("Exponente: ");
                        double exp = leerDouble();
                        double res = calc.potencia(base, exp);
                        System.out.println("= " + res);
                    }

                    case 7 -> {
                        System.out.print("Número: ");
                        double num = leerDouble();
                        System.out.print("Base del logaritmo (ej: 10, 2, e≈2.718): ");
                        double base = leerDouble();
                        double res = calc.logaritmo(num, base);
                        System.out.println("= " + res);
                    }

                    case 8 -> {
                        System.out.print("Número: ");
                        double num = leerDouble();
                        double res = calc.raizCuadrada(num);
                        System.out.println("= " + res);
                    }

                    case 9 -> System.out.println(calc.getHistorialTexto());
                    case 10 -> System.out.println(calc.getEstadisticasTexto());

                    case 0 -> System.out.println("¡Chao!");
                    default -> System.out.println("Opción no válida.");
                }
            } catch (IllegalArgumentException ex) {
                // Errores controlados (ej: división entre 0, log base inválida, etc.)
                System.out.println("Error: " + ex.getMessage());
            }

        } while (op != 0);

        sc.close();
    }

    // ----------------- Helpers -----------------

    private void menu() {
        System.out.println("\n--- CALCULADORA ---");
        System.out.println("1. Suma");
        System.out.println("2. Resta");
        System.out.println("3. Multiplicación");
        System.out.println("4. División");
        System.out.println("5. Módulo");
        System.out.println("6. Potencia");
        System.out.println("7. Logaritmo (cualquier base)");
        System.out.println("8. Raíz cuadrada");
        System.out.println("9. Historial");
        System.out.println("10. Estadísticas");
        System.out.println("0. Salir");
    }

    private int leerEntero() {
        while (!sc.hasNextInt()) {
            sc.next(); // descarta lo que no es int
            System.out.print("Ingresa un entero válido: ");
        }
        return sc.nextInt();
    }

    private double leerDouble() {
        while (!sc.hasNextDouble()) {
            sc.next(); // descarta lo que no es double
            System.out.print("Ingresa un número válido: ");
        }
        return sc.nextDouble();
    }

    // Interfaz funcional para reusar el mismo flujo en suma/resta/multi/div/mod
    private interface Operacion2 {
        double aplicar(double a, double b);
    }

    private void operarDosNumeros(String nombre, Operacion2 op) {
        System.out.print("Número 1: ");
        double n1 = leerDouble();
        System.out.print("Número 2: ");
        double n2 = leerDouble();
        double res = op.aplicar(n1, n2);
        System.out.println(nombre + " => " + res);
    }
}
