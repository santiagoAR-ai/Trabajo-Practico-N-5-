import buffer.BufferCircular;
import config.Configuracion;
import gui.VentanaPrincipal;
import hilos.Consumidor;
import hilos.Productor;

import javax.swing.*;
import java.lang.reflect.InvocationTargetException;


public class Main {

    public static void main(String[] args) throws InterruptedException, InvocationTargetException {


        VentanaPrincipal[] ventanaRef = new VentanaPrincipal[1];
        SwingUtilities.invokeAndWait(() -> {
            ventanaRef[0] = new VentanaPrincipal();
            ventanaRef[0].setVisible(true);
        });

        VentanaPrincipal ventana = ventanaRef[0];


        BufferCircular buffer = new BufferCircular(ventana);


        Thread[] productores  = new Thread[Configuracion.NUM_PRODUCTORES];
        Thread[] consumidores = new Thread[Configuracion.NUM_CONSUMIDORES];

        for (int i = 0; i < Configuracion.NUM_PRODUCTORES; i++) {
            productores[i] = new Productor(i + 1, buffer, ventana);
        }
        for (int i = 0; i < Configuracion.NUM_CONSUMIDORES; i++) {
            consumidores[i] = new Consumidor(i + 1, buffer, ventana);
        }


        for (Thread p : productores)  p.start();
        for (Thread c : consumidores) c.start();


        for (Thread p : productores)  p.join();
        for (Thread c : consumidores) c.join();

        System.out.println("\n=== Todos los hilos finalizaron correctamente ===");
    }
}