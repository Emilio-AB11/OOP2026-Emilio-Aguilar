package edu.emilio.aguilar.actividad.actividad1.ui;

import edu.emilio.aguilar.actividad.actividad1.process.ShopManager;

public class Main {
        public static void main(String[] args) {
            ShopManager manager = new ShopManager();
            Cli interfaz = new Cli(manager);
            interfaz.start();
        }
}
