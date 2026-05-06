package org.example.devices.tv.adapters;

import java.util.Objects;

import org.example.devices.tv.DispositivoManipulacionTV;
import org.example.devices.tv.wifi.SmartPhone;

/**
 * Adapter (Adaptador) que permite usar un {@link SmartPhone} como si fuera un
 * {@link DispositivoManipulacionTV}.
 * <p>
 * El sistema "habla" con {@code DispositivoManipulacionTV}. Este adaptador traduce cada operación
 * (encender/apagar/volumen/entrada) a la secuencia WiFi requerida por {@code SmartPhone}.
 */
public class SmartPhoneAdapter implements DispositivoManipulacionTV {

    private final SmartPhone phone;

    public SmartPhoneAdapter(SmartPhone phone) {
        this.phone = Objects.requireNonNull(phone, "phone");
    }

    @Override
    public void encender() {
        // Encender = iniciarAplicación, escanear, seleccionar, iniciarDispositivo
        phone.iniciarAplicacion();
        phone.escanearDispositivosEnLaRed();
        phone.seleccionarDispositivo();
        phone.iniciarDispositivo();
    }

    @Override
    public void apagar() {
        // Apagar = iniciarAplicación, escanear, seleccionar, detenerDispositivo
        phone.iniciarAplicacion();
        phone.escanearDispositivosEnLaRed();
        phone.seleccionarDispositivo();
        phone.detenerDispositivo();
    }

    @Override
    public void manipularVolumen(int delta) {
        // ManipularVolumen = iniciarAplicación, escanear, seleccionar, manipularVolumen
        phone.iniciarAplicacion();
        phone.escanearDispositivosEnLaRed();
        phone.seleccionarDispositivo();
        phone.manipularVolumen(delta);
    }

    @Override
    public void cambiarEntrada(String entrada) {
        // CambiarEntrada = iniciarAplicación, escanear, seleccionar, cambiarEntrada
        phone.iniciarAplicacion();
        phone.escanearDispositivosEnLaRed();
        phone.seleccionarDispositivo();
        phone.cambiarEntrada(entrada);
    }
}

