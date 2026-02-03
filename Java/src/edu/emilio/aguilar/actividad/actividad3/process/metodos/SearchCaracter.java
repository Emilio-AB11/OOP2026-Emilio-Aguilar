package edu.emilio.aguilar.actividad.actividad3.process.metodos;

public class SearchCaracter {

    public static int primeraUbicacion(String texto, char caracter) {


        for (int i = 0; i < texto.length(); i++) {
            if (texto.charAt(i) == caracter) {
                return i;
            }
        }


        return -1;
    }

    public static void main(String[] args) {

        System.out.println(primeraUbicacion("hola", 'o'));
        System.out.println(primeraUbicacion("hola", 'r'));
    }
}
