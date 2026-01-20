package edu.emilio.aguilar.actividad.Actividad2.operaciones;

/**
 * Operacion de exponenciacion o potencia.
 * Calcula potencias mediante multiplicaciones sucesivas (que usan sumas).
 * @author Emilio Banuelos
 * @version 2.0
 */
public class Potencia {
    
    /**
     * Calcula la potencia de una base elevada a un exponente.
     * @param base numero base
     * @param exponente potencia a elevar
     * @return base elevada a la potencia exponente
     */
    public double calcular(double base, double exponente) {
        if (exponente == 0) {
            return 1;
        }
        
        double resultado = 1;
        boolean esNegativo = false;
        
        if (exponente < 0) {
            esNegativo = true;
            exponente = -exponente;
        }
        
        // Multiplicar la base consigo misma exponente veces
        // Cada multiplicacion se hace con sumas
        for (int i = 0; i < (int)exponente; i++) {
            double temporal = 0;
            // Multiplicar resultado * base usando sumas
            for (int j = 0; j < (int)base; j++) {
                temporal = temporal + resultado;
            }
            resultado = temporal;
        }
        
        if (esNegativo) {
            // Para exponente negativo: 1/resultado
            resultado = 1.0 / resultado;
        }
        
        return resultado;
    }
}
