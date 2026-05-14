import buffer.BufferCircular;
import config.Configuracion;
import hilos.Consumidor;
import hilos.Productor;


public class Main {

    public static void main(String[] args) throws InterruptedException {

        System.out.println("=== Problema del Productor-Consumidor con Semáforos ===");
        System.out.printf("Buffer: %d posiciones | Productores: %d | Consumidores: %d | Ítems por hilo: %d%n%n",
                Configuracion.BUFFER_SIZE,
                Configuracion.NUM_PRODUCTORES,
                Configuracion.NUM_CONSUMIDORES,
                Configuracion.ITEMS_POR_HILO);


        BufferCircular buffer = new BufferCircular();


        Thread[] productores  = new Thread[Configuracion.NUM_PRODUCTORES];
        Thread[] consumidores = new Thread[Configuracion.NUM_CONSUMIDORES];

        for (int i = 0; i < Configuracion.NUM_PRODUCTORES; i++) {
            productores[i] = new Productor(i + 1, buffer);
        }
        for (int i = 0; i < Configuracion.NUM_CONSUMIDORES; i++) {
            consumidores[i] = new Consumidor(i + 1, buffer);
        }


        for (Thread p : productores)  p.start();
        for (Thread c : consumidores) c.start();


        for (Thread p : productores)  p.join();
        for (Thread c : consumidores) c.join();

        System.out.println("\n=== Todos los hilos finalizaron correctamente ===");
    }
}