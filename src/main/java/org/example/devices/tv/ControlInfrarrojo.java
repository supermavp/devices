package org.example.devices.tv;

/**
 * Implementación "clásica" de control del televisor mediante infrarrojo.
 * <p>
 * Esta clase ya funcionaba con la jerarquía original, sin necesidad de cambios.
 */
public class ControlInfrarrojo implements DispositivoManipulacionTV {

    private final String modelo;

    public ControlInfrarrojo(String modelo) {
        this.modelo = modelo;
    }

    @Override
    public void encender() {
        System.out.println("[ControlInfrarrojo " + modelo + "] enviar señal IR: ENCENDER");
    }

    @Override
    public void apagar() {
        System.out.println("[ControlInfrarrojo " + modelo + "] enviar señal IR: APAGAR");
    }

    @Override
    public void manipularVolumen(int delta) {
        System.out.println("[ControlInfrarrojo " + modelo + "] enviar señal IR: VOLUMEN (" + delta + ")");
    }

    @Override
    public void cambiarEntrada(String entrada) {
        System.out.println("[ControlInfrarrojo " + modelo + "] enviar señal IR: CAMBIAR ENTRADA (" + entrada + ")");
    }
}

