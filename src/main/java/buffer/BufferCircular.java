package buffer;

import config.Configuracion;
import gui.VentanaPrincipal;

import java.util.concurrent.Semaphore;

public class BufferCircular {

    private final int[]     buffer;
    private int in;
    private int out;

    private final Semaphore mutex;
    private final Semaphore empty;
    private final Semaphore full;

    private final VentanaPrincipal ventana;

    public BufferCircular(VentanaPrincipal ventana) {
        this.ventana = ventana;

        buffer = new int[Configuracion.BUFFER_SIZE];
        in     = 0;
        out    = 0;
        mutex  = new Semaphore(1);
        empty  = new Semaphore(Configuracion.BUFFER_SIZE);
        full   = new Semaphore(0);
    }

    public void producir(int item) throws InterruptedException {
        empty.acquire();
        mutex.acquire();

        buffer[in] = item;
        System.out.printf("  [BUFFER] Escribió %d en posición [%d]%n", item, in);

        ventana.getPanelBuffer().ocupar(in, item);
        ventana.getPanelContadores().incrementarProducidos();

        in = (in + 1) % Configuracion.BUFFER_SIZE;

        mutex.release();
        full.release();
    }


    public int consumir() throws InterruptedException {
        full.acquire();
        mutex.acquire();

        int item = buffer[out];
        System.out.printf("  [BUFFER] Leyó    %d de posición [%d]%n", item, out);

        ventana.getPanelBuffer().liberar(out);
        ventana.getPanelContadores().incrementarConsumidos();

        out = (out + 1) % Configuracion.BUFFER_SIZE;

        mutex.release();
        empty.release();

        return item;
    }
}