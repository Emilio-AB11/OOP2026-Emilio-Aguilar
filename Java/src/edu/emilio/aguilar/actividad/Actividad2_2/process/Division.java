package edu.emilio.aguilar.actividad.Actividad2_2.process;

public class Division {
    private final Resta resta;

    public Division(Resta resta) {
        this.resta = resta;
    }

    public double calcular(double x, double y) {
        if (y == 0) {
            throw new IllegalArgumentException("No se puede dividir entre cero.");
        }

        boolean negativo = (x < 0) ^ (y < 0);

        double a = Math.abs(x);
        double b = Math.abs(y);

        double cociente = 0;
        double resto = a;

        while (resto >= b) {
            resto = resta.calcular(resto, b);
            cociente++;
        }

        return negativo ? -cociente : cociente;
    }
}
