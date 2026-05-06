package org.example.devices.tv;

/**
 * Abstracción que representa cualquier mecanismo de manipulación de un TV.
 * <p>
 * El resto del sistema depende de esta interfaz (encender, apagar, volumen, entrada).
 */
public interface DispositivoManipulacionTV {

    /**
     * Enciende el televisor.
     */
    void encender();

    /**
     * Apaga el televisor.
     */
    void apagar();

    /**
     * Manipula el volumen del televisor.
     *
     * @param delta incremento/decremento (p. ej. +1, -5)
     */
    void manipularVolumen(int delta);

    /**
     * Cambia la entrada del televisor.
     *
     * @param entrada nombre lógico de la entrada (p. ej. "HDMI1", "TV", "AV")
     */
    void cambiarEntrada(String entrada);
}

