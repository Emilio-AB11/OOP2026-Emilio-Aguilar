package edu.emilio.aguilar.actividad.Actividad2.operaciones;

// multiplicacion con puras sumas
public class Multiplicacion {
    
    public double calcular(double x, double y) {
        double producto = 0;
        boolean negativo = false;
        
        if (y < 0) {
            negativo = true;
            y = -y;
        }
        
        // sumar x, y veces
        for (int i = 0; i < (int)y; i++) {
            producto = producto + x;
        }
        
        if (negativo) {
            producto = -producto;
        }
        
        return producto;
    }
}
