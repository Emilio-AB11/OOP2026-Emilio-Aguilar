package edu.emilio.aguilar.actividad.Actividad2.process;

import edu.emilio.aguilar.actividad.Actividad2.operaciones.*;

import java.util.*;

/**
 * Calculadora 
 * @author Emilio Banuelos
 */
public class Calculadora {
    
    private List<String> historial;
    private Set<String> ops;  // tipos de operaciones
    private Map<String, Integer> contador;
    
    private Suma suma;
    private Resta resta;
    private Multiplicacion multiplicacion;
    private Division division;
    private Modulo modulo;
    private Potencia potencia;
    private Logaritmo logaritmo;
    private RaizCuadrada raizCuadrada;
    
    public Calculadora() {
        historial = new ArrayList<>();
        ops = new HashSet<>();
        contador = new HashMap<>();
        
        suma = new Suma();
        resta = new Resta();
        multiplicacion = new Multiplicacion();
        division = new Division();
        modulo = new Modulo();
        potencia = new Potencia();
        logaritmo = new Logaritmo();
        raizCuadrada = new RaizCuadrada();
    }
    
    public double sumar(double x, double y) {
        double res = suma.calcular(x, y);
        guardar("Suma", x + " + " + y + " = " + res);
        return res;
    }
    
    public double restar(double x, double y) {
        double res = resta.calcular(x, y);
        guardar("Resta", x + " - " + y + " = " + res);
        return res;
    }
    
    public double multiplicar(double x, double y) {
        double res = multiplicacion.calcular(x, y);
        guardar("Multiplicacion", x + " * " + y + " = " + res);
        return res;
    }
    
    public double dividir(double x, double y) {
        double res = division.calcular(x, y);
        guardar("Division", x + " / " + y + " = " + res);
        return res;
    }
    
    public double modulo(double x, double y) {
        double res = modulo.calcular(x, y);
        guardar("Modulo", x + " % " + y + " = " + res);
        return res;
    }
    
    public double potencia(double base, double exp) {
        double res = potencia.calcular(base, exp);
        guardar("Potencia", base + " ^ " + exp + " = " + res);
        return res;
    }
    
    //  mejorar la precision del logaritmo
    public double logaritmo(double num) {
        double res = logaritmo.calcular(num);
        guardar("Logaritmo", "ln(" + num + ") = " + res);
        return res;
    }
    
    public double raizCuadrada(double num) {
        double res = raizCuadrada.calcular(num);
        guardar("Raiz", "sqrt(" + num + ") = " + res);
        return res;
    }
    
    // guarda en las 3 estructuras
    private void guardar(String tipo, String desc) {
        historial.add(desc);
        ops.add(tipo);
        
        if (contador.containsKey(tipo)) {
            contador.put(tipo, contador.get(tipo) + 1);
        } else {
            contador.put(tipo, 1);
        }
    }
    
    public void mostrarHistorial() {
        System.out.println("\nHISTORIAL:");
        if (historial.isEmpty()) {
            System.out.println("vacio");
        } else {
            for (int i = 0; i < historial.size(); i++) {
                System.out.println((i + 1) + ". " + historial.get(i));
            }
        }
    }
    
    public void mostrarEstadisticas() {
        System.out.println("\nESTADISTICAS:");
        System.out.println("Total: " + historial.size());
        System.out.println("Tipos: " + ops.size());
        
        System.out.println("\nContador:");
        for (String tipo : contador.keySet()) {
            System.out.println("  " + tipo + ": " + contador.get(tipo));
        }
    }
}
