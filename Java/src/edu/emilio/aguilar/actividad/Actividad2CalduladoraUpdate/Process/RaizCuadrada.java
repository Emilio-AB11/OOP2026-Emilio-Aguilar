package edu.emilio.aguilar.actividad.Actividad2CalduladoraUpdate.Process;

public class RaizCuadrada {

    public double calcular(double valor) {
        if (valor < 0) {
            throw new IllegalArgumentException("No existe raíz cuadrada real de un número negativo.");
        }
        if (valor == 0) return 0;

        // Newton-Raphson (rápido y simple)
        double x = valor;
        double tolerancia = 1e-7;

        while (true) {
            double siguiente = (x + valor / x) / 2.0;
            if (Math.abs(siguiente - x) < tolerancia) {
                return siguiente;
            }
            x = siguiente;
        }
    }
}
