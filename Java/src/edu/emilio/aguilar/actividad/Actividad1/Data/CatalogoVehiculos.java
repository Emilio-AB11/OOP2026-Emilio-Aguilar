package edu.emilio.aguilar.actividad.Actividad1.Data;

import java.util.ArrayList;
import java.util.List;

public class CatalogoVehiculos {

    public static List<Vehiculo> obtenerCatalogo() {
        List<Vehiculo> catalogo = new ArrayList<>();

        catalogo.add(new Vehiculo("BYD Sealion 7", "BYD", "Negro", "313 CV (electrico)", "Automática", "Pantalla 10\", cámara reversa"));
        catalogo.add(new Vehiculo("BYD Dolphin Mini", "BYD", "Blanco", "73 CV", "Automática", "sensores de punto muerto"));
        catalogo.add(new Vehiculo("BYD Yuan Pro", "BYD", "Azul", "174 CV (electrico)", "Automatica", "Conectividad inalambrica, rines mas grandes"));
        catalogo.add(new Vehiculo("BYD Seal Version Electrica", "BYD", "Gris", "290 CV (electrico)", "Automática", "4x4, caja reforzada"));

        return catalogo;
    }

    public static Vehiculo buscarPorModelo(String modelo) {
        for (Vehiculo v : obtenerCatalogo()) {
            if (v.getModelo().equalsIgnoreCase(modelo)) return v;
        }
        return null;
    }
}
