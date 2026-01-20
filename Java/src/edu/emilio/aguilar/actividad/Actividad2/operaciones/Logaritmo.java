package edu.emilio.aguilar.actividad.Actividad2.operaciones;

// aproximacion del logaritmo, no es exacto
public class Logaritmo {
    
    public double calcular(double num) {
        if (num <= 0) {
            System.out.println("Error: logaritmo de numero negativo");
            return 0;
        }
        
        double e = 2.718;
        double res = 0;
        double val = num;
        
        while (val > e) {
            double temp = val;
            while (temp >= e) {
                temp = temp - e;
            }
            val = val - e;
            res = res + 1;
        }
        
        return res;
    }
}
