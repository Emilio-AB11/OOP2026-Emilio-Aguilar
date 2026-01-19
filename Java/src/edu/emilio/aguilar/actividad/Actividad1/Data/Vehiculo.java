package edu.emilio.aguilar.actividad.Actividad1.Data;

public class Vehiculo {
    private final String modelo;
    private final String marca;
    private final String color;
    private final String motor;
    private final String transmision;
    private final String extra;

    public Vehiculo(String modelo, String marca, String color, String motor, String transmision, String extra) {
        this.modelo = modelo;
        this.marca = marca;
        this.color = color;
        this.motor = motor;
        this.transmision = transmision;
        this.extra = extra;
    }

    public String getModelo() { return modelo; }
    public String getMarca() { return marca; }
    public String getColor() { return color; }
    public String getMotor() { return motor; }
    public String getTransmision() { return transmision; }
    public String getExtra() { return extra; }

    public String resumen() {
        return "Modelo: " + modelo + "\n" +
                "Marca: " + marca + "\n" +
                "Color: " + color + "\n" +
                "Motor: " + motor + "\n" +
                "Transmisión: " + transmision + "\n" +
                "Extras: " + extra + "\n";
    }
}
