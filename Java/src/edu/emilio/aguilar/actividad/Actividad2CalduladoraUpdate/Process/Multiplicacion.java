package edu.emilio.aguilar.actividad.Actividad2CalduladoraUpdate.Process;

public class Multiplicacion extends OperacionBase {

    public double calcular(double x, double y) {
        boolean neg = (x < 0) ^ (y < 0);

        double a = Math.abs(x);
        int veces = (int) Math.abs(y);

        double res = 0;
        for (int i = 0; i < veces; i++) {
            res = sumar(res, a);
        }

        return neg ? -res : res;
    }
}
