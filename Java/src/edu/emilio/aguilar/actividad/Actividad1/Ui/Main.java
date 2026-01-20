package edu.emilio.aguilar.actividad.Actividad1.Ui;

import edu.emilio.aguilar.actividad.Actividad1.Process.ShopManager;

public class Main {
        public static void main(String[] args) {
            ShopManager manager = new ShopManager();
            cli interfaz = new cli(manager);
            interfaz.start();
        }
}
