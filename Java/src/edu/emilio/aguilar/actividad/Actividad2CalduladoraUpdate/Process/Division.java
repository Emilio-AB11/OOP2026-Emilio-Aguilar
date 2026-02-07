package edu.emilio.aguilar.actividad.Actividad2CalduladoraUpdate.Process;

public class Division extends OperacionBase {

    public double calcular(double x, double y) {
        if (y == 0) throw new IllegalArgumentException("No se puede dividir entre cero.");

        boolean neg = (x < 0) ^ (y < 0);

        double a = Math.abs(x);
        double b = Math.abs(y);

        double cociente = 0;
        double resto = a;

        while (resto >= b) {
            resto = restar(resto, b);
            cociente = sumar(cociente, 1);
        }

        return neg ? -cociente : cociente;
    }
}
