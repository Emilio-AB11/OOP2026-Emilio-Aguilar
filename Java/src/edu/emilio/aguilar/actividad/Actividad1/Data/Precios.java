package edu.emilio.aguilar.actividad.Actividad1.Data;

import java.util.HashMap;
import java.util.Map;

public class Precios {
    private static final Map<String, Double> PRECIOS = new HashMap<>();

    static {
        // Cambias precios aquí y listo
        PRECIOS.put("BYD Sealion 7", 949800.0);
        PRECIOS.put("BYD Dolphin Mini", 399900.0);
        PRECIOS.put("BYD Yuan Pro", 579999.0);
        PRECIOS.put("BYD Seal Electrico", 778999.0);
    }

    public static double getPrecio(String modelo) {
        return PRECIOS.getOrDefault(modelo, 0.0);
    }

    public static Map<String, Double> getTodos() {
        return PRECIOS;
    }

    public static void setPrecio(String modelo, double nuevoPrecio) {
        PRECIOS.put(modelo, nuevoPrecio);
    }
}

