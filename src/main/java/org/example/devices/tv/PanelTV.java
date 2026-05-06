package org.example.devices.tv;

/**
 * Implementación "clásica" del panel físico del televisor.
 * <p>
 * Expone exactamente las operaciones del sistema (encender, apagar, volumen, entrada).
 */
public class PanelTV implements DispositivoManipulacionTV {

    private final String ubicacion;

    public PanelTV(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    @Override
    public void encender() {
        System.out.println("[PanelTV " + ubicacion + "] presionar botón: ENCENDER");
    }

    @Override
    public void apagar() {
        System.out.println("[PanelTV " + ubicacion + "] presionar botón: APAGAR");
    }

    @Override
    public void manipularVolumen(int delta) {
        System.out.println("[PanelTV " + ubicacion + "] presionar botón: VOLUMEN (" + delta + ")");
    }

    @Override
    public void cambiarEntrada(String entrada) {
        System.out.println("[PanelTV " + ubicacion + "] presionar botón: ENTRADA (" + entrada + ")");
    }
}

