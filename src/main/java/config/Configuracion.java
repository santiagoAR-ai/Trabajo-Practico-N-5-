package config;


public class Configuracion {

    private Configuracion() {}

    public static final int BUFFER_SIZE      = 5;

    public static final int NUM_PRODUCTORES  = 2;

    public static final int NUM_CONSUMIDORES = 3;

    public static final int ITEMS_POR_HILO   = 5;

    public static final int DELAY_PRODUCTOR  = 500;

    public static final int DELAY_CONSUMIDOR = 800;

    public static final int DELAY_GUI        = 100;

    public static final String TITULO_VENTANA = "Productor-Consumidor con Semáforos";
}
