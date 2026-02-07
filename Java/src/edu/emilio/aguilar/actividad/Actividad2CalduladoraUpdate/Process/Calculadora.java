package edu.emilio.aguilar.actividad.Actividad2CalduladoraUpdate.Process;

import java.util.*;

public class Calculadora {
    private final List<String> historial = new ArrayList<>();
    private final Set<String> tiposOperacion = new HashSet<>();
    private final Map<String, Integer> contador = new HashMap<>();

    private final Suma suma = new Suma();
    private final Resta resta = new Resta();
    private final Multiplicacion multiplicacion = new Multiplicacion();
    private final Division division = new Division();
    private final Modulo modulo = new Modulo(resta);
    private final Potencia potencia = new Potencia(multiplicacion);
    private final Logaritmo logaritmo = new Logaritmo();
    private final RaizCuadrada raizCuadrada = new RaizCuadrada();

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
        guardar("Multiplicación", x + " * " + y + " = " + res);
        return res;
    }

    public double dividir(double x, double y) {
        double res = division.calcular(x, y);
        guardar("División", x + " / " + y + " = " + res);
        return res;
    }

    public double modulo(double x, double y) {
        double res = modulo.calcular(x, y);
        guardar("Módulo", x + " % " + y + " = " + res);
        return res;
    }

    public double potencia(double base, double exp) {
        double res = potencia.calcular(base, exp);
        guardar("Potencia", base + " ^ " + exp + " = " + res);
        return res;
    }

    public double logaritmo(double num, double base) {
        double res = logaritmo.calcular(num, base);
        guardar("Logaritmo", "log_" + base + "(" + num + ") = " + res);
        return res;
    }

    public double raizCuadrada(double num) {
        double res = raizCuadrada.calcular(num);
        guardar("Raíz", "sqrt(" + num + ") = " + res);
        return res;
    }

    private void guardar(String tipo, String desc) {
        historial.add(desc);
        tiposOperacion.add(tipo);
        contador.put(tipo, contador.getOrDefault(tipo, 0) + 1);
    }

    // Devuelve texto listo para imprimir (pero NO imprime)
    public String getHistorialTexto() {
        StringBuilder sb = new StringBuilder("\nHISTORIAL:\n");
        if (historial.isEmpty()) {
            sb.append("(vacío)\n");
            return sb.toString();
        }
        for (int i = 0; i < historial.size(); i++) {
            sb.append(i + 1).append(". ").append(historial.get(i)).append("\n");
        }
        return sb.toString();
    }

    public String getEstadisticasTexto() {
        StringBuilder sb = new StringBuilder("\nESTADÍSTICAS:\n");
        sb.append("Total operaciones: ").append(historial.size()).append("\n");
        sb.append("Tipos distintos: ").append(tiposOperacion.size()).append("\n");
        sb.append("\nContador:\n");
        for (String tipo : contador.keySet()) {
            sb.append("  ").append(tipo).append(": ").append(contador.get(tipo)).append("\n");
        }
        return sb.toString();
    }









































































































































































}
