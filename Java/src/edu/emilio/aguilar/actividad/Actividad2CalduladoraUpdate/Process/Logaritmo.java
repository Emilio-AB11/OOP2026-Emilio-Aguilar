package edu.emilio.aguilar.actividad.Actividad2CalduladoraUpdate.Process;

public class Logaritmo {
    public double calcular(double num, double base) {
        if (num <= 0) {
            throw new IllegalArgumentException("El número del logaritmo debe ser > 0.");
        }
        if (base <= 0 || base == 1) {
            throw new IllegalArgumentException("La base debe ser > 0 y diferente de 1.");
        }

        // Cambio de base: log_base(num) = ln(num) / ln(base)
        return Math.log(num) / Math.log(base);
    }











}
