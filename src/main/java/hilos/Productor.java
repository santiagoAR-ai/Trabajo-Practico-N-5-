package hilos;

import buffer.BufferCircular;
import config.Configuracion;


public class Productor extends Thread {

    private final int id;
    private final BufferCircular buffer;

    public Productor(int id, BufferCircular buffer) {
        this.id = id;
        this.buffer = buffer;
    }

    @Override
    public void run() {
        for (int i = 0; i < Configuracion.ITEMS_POR_HILO; i++) {
            int item = (id * 100) + i;

            try {
                System.out.printf("[Productor %d] Produciendo ítem: %d%n", id, item);
                buffer.producir(item);
                System.out.printf("[Productor %d] Ítem %d depositado correctamente.%n", id, item);

                Thread.sleep((long)(Math.random() * Configuracion.DELAY_PRODUCTOR));

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        System.out.printf("[Productor %d] Finalizó.%n", id);
    }
}