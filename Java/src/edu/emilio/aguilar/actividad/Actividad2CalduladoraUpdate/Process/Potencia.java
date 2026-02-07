package edu.emilio.aguilar.actividad.Actividad2CalduladoraUpdate.Process;

public class Potencia {

    private final Multiplicacion multiplicacion;

    public Potencia(Multiplicacion multiplicacion) {
        this.multiplicacion = multiplicacion;
    }

    public double calcular(double base, double exponente) {

        // Si NO es entero, usamos Math.pow para hacerlo correcto con decimales
        if (exponente != (int) exponente) {
            if (base == 0 && exponente < 0) {
                throw new IllegalArgumentException("0 no puede elevarse a un exponente negativo.");
            }
            return Math.pow(base, exponente);
        }

        int exp = (int) exponente;

        if (exp == 0) return 1;

        boolean negativo = exp < 0;
        if (negativo) exp = -exp;

        double resultado = 1;
        for (int i = 0; i < exp; i++) {
            resultado = multiplicacion.calcular(resultado, base);
        }

        return negativo ? (1.0 / resultado) : resultado;
    }
}
