package edu.emilio.aguilar.actividad.Actividad2.iu;

import edu.emilio.aguilar.actividad.Actividad2.process.Calculadora;

import java.util.Scanner;

public class Main {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Calculadora calc = new Calculadora();
    
        int op = 0;
        
        do {
            menu();
            System.out.print("Opcion: ");
            
            op = sc.nextInt();
            
            int n1 = 0;
            int n2 = 0;
            double res = 0;
            
            switch (op) {
                case 1:
                    System.out.print("Numero 1: ");
                    n1 = sc.nextInt();
                    System.out.print("Numero 2: ");
                    n2 = sc.nextInt();
                    res = calc.sumar(n1, n2);
                    System.out.println("= " + res);
                    break;
                    
                case 2:
                    System.out.print("Numero 1: ");
                    n1 = sc.nextInt();
                    System.out.print("Numero 2: ");
                    n2 = sc.nextInt();
                    res = calc.restar(n1, n2);
                    System.out.println("= " + res);
                    break;
                    
                case 3:
                    System.out.print("Numero 1: ");
                    n1 = sc.nextInt();
                    System.out.print("Numero 2: ");
                    n2 = sc.nextInt();
                    res = calc.multiplicar(n1, n2);
                    System.out.println("= " + res);
                    break;
                    
                case 4:
                    System.out.print("Numero 1: ");
                    n1 = sc.nextInt();
                    System.out.print("Numero 2: ");
                    n2 = sc.nextInt();
                    res = calc.dividir(n1, n2);
                    System.out.println("= " + res);
                    break;
                    
                case 5:
                    System.out.print("Numero 1: ");
                    n1 = sc.nextInt();
                    System.out.print("Numero 2: ");
                    n2 = sc.nextInt();
                    res = calc.modulo(n1, n2);
                    System.out.println("= " + res);
                    break;
                    
                case 6:
                    System.out.print("Base: ");
                    n1 = sc.nextInt();
                    System.out.print("Exponente: ");
                    n2 = sc.nextInt();
                    res = calc.potencia(n1, n2);
                    System.out.println("= " + res);
                    break;
                    
                case 7:
                    System.out.print("Numero: ");
                    n1 = sc.nextInt();
                    res = calc.logaritmo(n1);
                    System.out.println("= " + res);
                    break;
                    
                case 8:
                    System.out.print("Numero: ");
                    n1 = sc.nextInt();
                    res = calc.raizCuadrada(n1);
                    System.out.println("= " + res);
                    break;
                    
                case 9:
                    calc.mostrarHistorial();
                    break;
                    
                case 10:
                    calc.mostrarEstadisticas();
                    break;
                    
                case 0:
                    System.out.println("chao");
                    break;
                    
                default:
                    System.out.println("opcion no valida");
            }
            
        } while (op != 0);
        
        sc.close();
    }
    
    private static void menu() {
        System.out.println("\n--- CALCULADORA ---");
        System.out.println("1. Suma");
        System.out.println("2. Resta");
        System.out.println("3. Multiplicacion");
        System.out.println("4. Division");
        System.out.println("5. Modulo");
        System.out.println("6. Potencia");
        System.out.println("7. Logaritmo");
        System.out.println("8. Raiz cuadrada");
        System.out.println("9. Historial");
        System.out.println("10. Estadisticas");
        System.out.println("0. Salir");
    }
}
