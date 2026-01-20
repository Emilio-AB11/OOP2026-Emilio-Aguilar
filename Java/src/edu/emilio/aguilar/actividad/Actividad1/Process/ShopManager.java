package edu.emilio.aguilar.actividad.Actividad1.Process;

import edu.emilio.aguilar.actividad.Actividad1.Data.CatalogoVehiculos;
import edu.emilio.aguilar.actividad.Actividad1.Data.Vehiculo;

import java.util.ArrayList;
import java.util.List;

public class ShopManager {
    private String cliente;
    private final List<Ticket> tickets = new ArrayList<>();

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public String getCliente() {
        return cliente;
    }

    public boolean yaComproAlgo() {
        return !tickets.isEmpty();
    }

    public List<Vehiculo> getCatalogo() {
        return CatalogoVehiculos.obtenerCatalogo();
    }

    public Ticket comprar(String modeloElegido) {
        Vehiculo v = CatalogoVehiculos.buscarPorModelo(modeloElegido);
        if (v == null) return null;

        Ticket t = new Ticket(cliente, v);
        tickets.add(t);
        return t;
    }
}
