package edu.emilio.aguilar.actividad.Actividad2.operaciones;

/**
 * Operacion de modulo o residuo.
 * Calcula el resto de una division mediante restas.
 * @author Emilio Banuelos
 * @version 2.0
 */
public class Modulo {
    
    /**
     * Calcula el residuo de la division mediante restas sucesivas.
     * @param x dividendo
     * @param y divisor
     * @return el residuo de x entre y, o 0 si y es cero
     */
    public double calcular(double x, double y) {
        if (y == 0) {
            System.out.println("Error: modulo con divisor cero no permitido");
            return 0;
        }
        
        double residuo = x;
        
        // Convertir a valores absolutos
        if (x < 0) x = -x;
        if (y < 0) y = -y;
        
        residuo = x;
        
        // Restar hasta que el residuo sea menor que el divisor
        while (residuo >= y) {
            residuo = residuo - y;
        }
        
        return residuo;
    }
}
