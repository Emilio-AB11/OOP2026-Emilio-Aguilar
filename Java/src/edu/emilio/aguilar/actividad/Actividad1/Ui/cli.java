package edu.emilio.aguilar.actividad.Actividad1.Ui;

import edu.emilio.aguilar.actividad.Actividad1.Data.Precios;
import edu.emilio.aguilar.actividad.Actividad1.Data.Vehiculo;
import edu.emilio.aguilar.actividad.Actividad1.Process.ShopManager;
import edu.emilio.aguilar.actividad.Actividad1.Process.Ticket;

import java.util.List;
import java.util.Map;
import java.util.Scanner;




public class cli {
    private final ShopManager manager;
    private final Scanner sc = new Scanner(System.in);

    public cli(ShopManager manager) {
        this.manager = manager;
    }

    public void start() {
        pedirCliente();
        loopMenu();
    }

    private void pedirCliente() {
        System.out.print("Ingresa tu nombre: ");
        String nombre = sc.nextLine().trim();
        manager.setCliente(nombre);
        System.out.println("\nBienvenido, " + manager.getCliente() + " 👋\n");
    }

    private void loopMenu() {
        boolean salir = false;

        while (!salir) {
            imprimirMenu();
            String op = sc.nextLine().trim();

            switch (op) {
                case "1":
                    mostrarModelos();
                    break;
                case "2":
                    comprarAuto();
                    break;
                case "3":
                    if (manager.yaComproAlgo()) {
                        comprarAuto();
                    } else {
                        System.out.println("⚠ Esa opción aparece después de tu primera compra.");
                    }
                    break;
                case "0":
                    salir = true;
                    System.out.println("Saliendo... 👋");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        }
    }

    private void imprimirMenu() {
        System.out.println("======= MENÚ =======");
        System.out.println("1) Mostrar modelos");
        System.out.println("2) Comprar");
        if (manager.yaComproAlgo()) {
            System.out.println("3) Comprar otro auto");
        }
        System.out.println("0) Salir");
        System.out.print("Elige una opción: ");
    }

    private void mostrarModelos() {
        System.out.println("\n--- CATÁLOGO ---");
        List<Vehiculo> catalogo = manager.getCatalogo();
        Map<String, Double> precios = Precios.getTodos();

        for (Vehiculo v : catalogo) {
            System.out.println(v.getModelo() + " - $" + precios.get(v.getModelo()));
            System.out.println(v.resumen());
        }
    }

    private void comprarAuto() {
        System.out.print("\nEscribe el MODELO exacto que quieres comprar: ");
        String modelo = sc.nextLine().trim();

        Ticket t = manager.comprar(modelo);

        if (t == null) {
            System.out.println("❌ No encontré ese modelo. Usa 'Mostrar modelos' para ver los nombres.");
            return;
        }

        System.out.println("\n✅ Compra realizada");
        System.out.println(t.imprimir());
    }
}
