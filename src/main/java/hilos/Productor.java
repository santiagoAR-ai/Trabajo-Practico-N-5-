package hilos;

import buffer.BufferCircular;
import config.Configuracion;
import gui.PanelActores;
import gui.VentanaPrincipal;


public class Productor extends Thread {

    private final int id;
    private final BufferCircular buffer;
    private final PanelActores panelActores;

    public Productor(int id, BufferCircular buffer, VentanaPrincipal ventana) {
        this.id = id;
        this.buffer = buffer;
        this.panelActores = ventana.getPanelActores();
    }

    @Override
    public void run() {
        for (int i = 0; i < Configuracion.ITEMS_POR_HILO; i++) {
            int item = (id * 100) + i;

            try {
                panelActores.actualizarProductor(id, PanelActores.ESTADO_PRODUCIENDO);
                System.out.printf("[Productor %d] Produciendo ítem: %d%n", id, item);

                Thread.sleep((long)(Math.random() * Configuracion.DELAY_PRODUCTOR));

                panelActores.actualizarProductor(id, PanelActores.ESTADO_ESPERANDO_ESPACIO);
                buffer.producir(item);

                System.out.printf("[Productor %d] Ítem %d depositado.%n", id, item);

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        panelActores.actualizarProductor(id, PanelActores.ESTADO_FINALIZADO);
        System.out.printf("[Productor %d] Finalizó.%n", id);
    }
}