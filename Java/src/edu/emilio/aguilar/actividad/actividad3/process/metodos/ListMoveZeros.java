package edu.emilio.aguilar.actividad.actividad3.process.metodos;

import java.util.ArrayList;
import java.util.List;

public class ListMoveZeros {

    public static List<Integer> moverCeros(List<Integer> lista) {

        List<Integer> resultado = new ArrayList<>();
        int ceros = 0;

        for (int numero : lista) {
            if (numero == 0) {
                ceros++;
            } else {
                resultado.add(numero);
            }
        }

        for (int i = 0; i < ceros; i++) {
            resultado.add(0);
        }

        return resultado;
    }

    public static void main(String[] args) {

        List<Integer> lista = new ArrayList<>(List.of(0, 2, 1, 4, 0, 2));

        List<Integer> resultado = moverCeros(lista);

        System.out.println(resultado); // [2, 1, 4, 2, 0, 0]
    }
}



