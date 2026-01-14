package edu.emilio.aguilar.actividad1.ui;

import edu.emilio.aguilar.actividad1.process.Switch;

public class CLI {
    public static void start(){
        Switch switch_wifi= new Switch();
        System.out.println("bienvenido al programa");
        System.out.println("el estado del switch es = "+ switch_wifi.isOn());
        if (switch_wifi.isOn()){
            System.out.println("Desea apagar el switch?");
        }else{
            System.out.println("desea prender el switch?");
        }
        System.out.println("el estado del switch es = "+switch_wifi.isOn());
    }

}
