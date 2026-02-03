package edu.emilio.aguilar.actividad.actividad3.process.metodos;

import java.util.ArrayList;
import java.util.List;

public class EvenNumbers {

    public static int contarPares(List<Integer> lista) {

        int contadorPares = 0;

        // Recorremos la lista
        for (int numero : lista) {
            if (numero % 2 == 0) {
                contadorPares++;
            }
        }

        return contadorPares;
    }


    public static void main(String[] args) {

        List<Integer> lista = new ArrayList<>(List.of(3, 4, 5, 8, 6));

        int resultado = contarPares(lista);

        System.out.println(resultado); // Output esperado: 2
    }
}