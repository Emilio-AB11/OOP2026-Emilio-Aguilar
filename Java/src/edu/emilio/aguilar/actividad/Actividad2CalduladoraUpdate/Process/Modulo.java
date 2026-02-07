package edu.emilio.aguilar.actividad.Actividad2CalduladoraUpdate.Process;

public class Modulo {

    private final Resta resta;

    public Modulo(Resta resta) {
        this.resta = resta;
    }

    public double calcular(double x, double y) {
        if (y == 0) {
            throw new IllegalArgumentException("No se puede sacar módulo con divisor cero.");
        }

        double a = Math.abs(x);
        double b = Math.abs(y);

        double residuo = a;

        while (residuo >= b) {
            residuo = resta.calcular(residuo, b);
        }

        // Si quieres que el signo del residuo siga el del dividendo:
        return (x < 0) ? -residuo : residuo;
    }

}
