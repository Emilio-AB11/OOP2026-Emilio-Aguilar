package edu.emilio.aguilar.actividad.actividad3.process.metodos;

public class InvesteString {
    public static String invertirCadena(String texto) {

        String invertida = "";


        for (int i = texto.length() - 1; i >= 0; i--) {
            invertida += texto.charAt(i);
        }

        return invertida;
    }

    public static void main(String[] args) {

        String resultado = invertirCadena("hola profe carlos");

        System.out.println(resultado);
    }
}