package edu.emilio.aguilar.actividad.Actividad1.Process;

import edu.emilio.aguilar.actividad.Actividad1.Data.Precios;
import edu.emilio.aguilar.actividad.Actividad1.Data.Vehiculo;

public class Ticket {
    private final String cliente;
    private final Vehiculo vehiculo;

    public Ticket(String cliente, Vehiculo vehiculo) {
        this.cliente = cliente;
        this.vehiculo = vehiculo;
    }

    public String imprimir() {
        double precio = Precios.getPrecio(vehiculo.getModelo());

        return "==============================\n" +
                "        TICKET DE COMPRA       \n" +
                "==============================\n" +
                "Cliente: " + cliente + "\n\n" +
                "DETALLES DEL VEHÍCULO:\n" +
                vehiculo.resumen() + "\n" +
                "Precio: $" + precio + "\n" +
                "==============================\n";
    }
}
