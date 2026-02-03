package edu.emilio.aguilar.actividad.actividad3.process.metodos;

public class ValidatePalindromo {

    public static boolean esPalindromo(String texto) {
        texto = texto.replace(" ", "").toLowerCase();

        int inicio = 0;
        int fin = texto.length() - 1;

        while (inicio < fin) {
            if (texto.charAt(inicio) != texto.charAt(fin)) {
                return false;
            }
            inicio++;
            fin--;
        }

        return true;
    }

    public static void main(String[] args) {
        System.out.println(esPalindromo("hola mundo"));
        System.out.println(esPalindromo("ana"));
    }
}