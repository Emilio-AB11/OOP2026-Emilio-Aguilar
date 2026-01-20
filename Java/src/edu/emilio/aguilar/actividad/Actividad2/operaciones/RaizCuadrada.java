package edu.emilio.aguilar.actividad.Actividad2.operaciones;

/**
 * Operacion de raiz cuadrada.
 * Calcula la raiz mediante aproximaciones iterativas usando sumas y restas.
 * @author Emilio Banuelos
 * @version 2.0
 */
public class RaizCuadrada {
    
    /**
     * Calcula la raiz cuadrada mediante metodo de aproximacion.
     * @param valor numero del cual calcular la raiz
     * @return raiz cuadrada aproximada de valor, o 0 si valor es negativo
     */
    public double calcular(double valor) {
        if (valor < 0) {
            System.out.println("Error: raiz cuadrada de numeros negativos no definida");
            return 0;
        }
        
        if (valor == 0) {
            return 0;
        }
        
        // Metodo iterativo de aproximacion
        double estimacion = valor;
        double precision = 0.0001;
        
        // Refinar la estimacion con sumas y restas
        while (true) {
            // Calcular cuadrado de la estimacion usando sumas
            double cuadrado = 0;
            for (int i = 0; i < (int)estimacion; i++) {
                cuadrado = cuadrado + estimacion;
            }
            
            // Verificar proximidad al resultado
            double diferencia = cuadrado - valor;
            if (diferencia < 0) diferencia = -diferencia;
            
            if (diferencia < precision) {
                break;
            }
            
            // Ajustar estimacion
            if (cuadrado > valor) {
                estimacion = estimacion - 0.01;
            } else {
                estimacion = estimacion + 0.01;
            }
        }
        
        return estimacion;
    }
}
