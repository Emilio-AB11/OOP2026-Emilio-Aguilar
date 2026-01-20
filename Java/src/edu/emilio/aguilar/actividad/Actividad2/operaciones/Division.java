package edu.emilio.aguilar.actividad.Actividad2.operaciones;

public class Division {
    
    public double calcular(double x, double y) {
        if (y == 0) {
            System.out.println("Error: division entre cero");
            return 0;
        }
        
        double cociente = 0;
        double resto = x;
        boolean negativo = false;
        
        if (x < 0 && y > 0 || x > 0 && y < 0) {
            negativo = true;
        }
        if (x < 0) x = -x;
        if (y < 0) y = -y;
        
        while (resto >= y) {
            resto = resto - y;
            cociente = cociente + 1;
        }
        
        if (negativo) {
            cociente = -cociente;
        }
        
        return cociente;
    }
}
