package org.example.devices.tv.wifi;

import java.util.Objects;

/**
 * Dispositivo que controla el TV vía WiFi usando una aplicación.
 * <p>
 * Nota importante: esta clase NO implementa {@code DispositivoManipulacionTV} porque su
 * flujo/operaciones internas son diferentes (requiere iniciar app, escanear, seleccionar, etc.).
 */
public class SmartPhone {

    private final String nombre;

    public SmartPhone(String nombre) {
        this.nombre = Objects.requireNonNull(nombre, "nombre");
    }

    public void iniciarAplicacion() {
        System.out.println("[SmartPhone " + nombre + "] iniciarAplicacion()");
    }

    public void escanearDispositivosEnLaRed() {
        System.out.println("[SmartPhone " + nombre + "] escanearDispositivosEnLaRed()");
    }

    public void seleccionarDispositivo() {
        System.out.println("[SmartPhone " + nombre + "] seleccionarDispositivo()");
    }

    public void iniciarDispositivo() {
        System.out.println("[SmartPhone " + nombre + "] iniciarDispositivo()");
    }

    public void detenerDispositivo() {
        System.out.println("[SmartPhone " + nombre + "] detenerDispositivo()");
    }

    public void manipularVolumen(int delta) {
        System.out.println("[SmartPhone " + nombre + "] manipularVolumen(" + delta + ")");
    }

    public void cambiarEntrada(String entrada) {
        System.out.println("[SmartPhone " + nombre + "] cambiarEntrada(" + entrada + ")");
    }
}

