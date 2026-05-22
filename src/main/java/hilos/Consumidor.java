package hilos;

import buffer.BufferCircular;
import config.Configuracion;
import gui.PanelActores;
import gui.VentanaPrincipal;

public class Consumidor extends Thread {

    private final int id;
    private final BufferCircular buffer;
    private final PanelActores panelActores;

    public Consumidor(int id, BufferCircular buffer, VentanaPrincipal ventana) {
        this.id = id;
        this.buffer = buffer;
        this.panelActores = ventana.getPanelActores();
    }

    @Override
    public void run() {
        for (int i = 0; i < Configuracion.ITEMS_POR_HILO; i++) {
            try {
                panelActores.actualizarConsumidor(id, PanelActores.ESTADO_ESPERANDO_ITEM);
                System.out.printf("[Consumidor %d] Esperando ítem...%n", id);

                int item = buffer.consumir();

                panelActores.actualizarConsumidor(id, PanelActores.ESTADO_CONSUMIENDO);
                System.out.printf("[Consumidor %d] Procesando ítem: %d%n", id, item);

                Thread.sleep((long)(Math.random() * Configuracion.DELAY_CONSUMIDOR));

                System.out.printf("[Consumidor %d] Ítem %d procesado.%n", id, item);

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        panelActores.actualizarConsumidor(id, PanelActores.ESTADO_FINALIZADO);
        System.out.printf("[Consumidor %d] Finalizó.%n", id);
    }
}