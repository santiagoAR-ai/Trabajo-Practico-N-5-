package hilos;

import buffer.BufferCircular;
import config.Configuracion;


public class Consumidor extends Thread {

    private final int id;
    private final BufferCircular buffer;

    public Consumidor(int id, BufferCircular buffer) {
        this.id = id;
        this.buffer = buffer;
    }

    @Override
    public void run() {
        for (int i = 0; i < Configuracion.ITEMS_POR_HILO; i++) {
            try {
                int item = buffer.consumir();
                System.out.printf("[Consumidor %d] Procesando ítem: %d%n", id, item);

                Thread.sleep((long)(Math.random() * Configuracion.DELAY_CONSUMIDOR));

                System.out.printf("[Consumidor %d] Ítem %d procesado correctamente.%n", id, item);

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        System.out.printf("[Consumidor %d] Finalizó.%n", id);
    }
}
