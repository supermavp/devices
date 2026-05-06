package org.example;

import org.example.devices.tv.ControlInfrarrojo;
import org.example.devices.tv.DispositivoManipulacionTV;
import org.example.devices.tv.PanelTV;
import org.example.devices.tv.adapters.SmartPhoneAdapter;
import org.example.devices.tv.wifi.SmartPhone;

/**
 * Ejemplo de uso del sistema (punto de entrada).
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("=== DEMO: Dispositivos de Manipulación de TV ===");

        DispositivoManipulacionTV controlIR = new ControlInfrarrojo("IR-X100");
        DispositivoManipulacionTV panelTV = new PanelTV("Frontal");
        DispositivoManipulacionTV smartphone = new SmartPhoneAdapter(new SmartPhone("Pixel-WiFi"));

        System.out.println("\n--- Usando Control Infrarrojo (clásico) ---");
        demo(controlIR);

        System.out.println("\n--- Usando Panel del TV (clásico) ---");
        demo(panelTV);

        System.out.println("\n--- Usando SmartPhone vía Adapter (WiFi) ---");
        demo(smartphone);
    }

    private static void demo(DispositivoManipulacionTV dispositivo) {
        dispositivo.encender();
        dispositivo.manipularVolumen(+3);
        dispositivo.cambiarEntrada("HDMI1");
        dispositivo.manipularVolumen(-1);
        dispositivo.apagar();
    }
}

