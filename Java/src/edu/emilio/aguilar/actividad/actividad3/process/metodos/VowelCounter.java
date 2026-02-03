package edu.emilio.aguilar.actividad.actividad3.process.metodos;

public class VowelCounter {
    public static int contarVocales(String texto) {

        int contador = 0;

        texto = texto.toLowerCase();

        for (int i = 0; i < texto.length(); i++) {
            char letra = texto.charAt(i);

            if (letra == 'a' || letra == 'e' || letra == 'i'
                    || letra == 'o' || letra == 'u') {
                contador++;
            }
        }

        return contador;
    }

    public static void main(String[] args) {

        System.out.println(contarVocales("hola"));      // 2
        System.out.println(contarVocales("murcielago"));// 5
    }
}

