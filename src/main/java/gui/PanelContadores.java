package gui;

import config.Configuracion;
import javax.swing.*;
import java.awt.*;

public class PanelContadores extends JPanel {

    private static final Color COLOR_FONDO      = new Color(30, 39, 46);
    private static final Color COLOR_PRODUCIDOS = new Color(46, 204, 113);   // verde
    private static final Color COLOR_CONSUMIDOS = new Color(52, 152, 219);   // azul
    private static final Color COLOR_TOTAL      = new Color(149, 165, 166);  // gris

    private final JLabel lblProducidos;
    private final JLabel lblConsumidos;
    private final JLabel lblEstado;
    private final JProgressBar barraProgreso;

    private final int totalEsperado;
    private int producidos = 0;
    private int consumidos = 0;

    public PanelContadores() {
        totalEsperado = Configuracion.NUM_PRODUCTORES * Configuracion.ITEMS_POR_HILO;

        setBackground(COLOR_FONDO);
        setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(52, 152, 219), 2),
                "Contadores",
                javax.swing.border.TitledBorder.CENTER,
                javax.swing.border.TitledBorder.TOP,
                new Font("Consolas", Font.BOLD, 13),
                new Color(52, 152, 219)
        ));
        setLayout(new GridLayout(4, 1, 6, 6));

        lblProducidos = new JLabel("Producidos: 0 / " + totalEsperado, SwingConstants.CENTER);
        lblProducidos.setForeground(COLOR_PRODUCIDOS);
        lblProducidos.setFont(new Font("Consolas", Font.BOLD, 14));
        add(lblProducidos);

        lblConsumidos = new JLabel("Consumidos: 0 / " + totalEsperado, SwingConstants.CENTER);
        lblConsumidos.setForeground(COLOR_CONSUMIDOS);
        lblConsumidos.setFont(new Font("Consolas", Font.BOLD, 14));
        add(lblConsumidos);

        barraProgreso = new JProgressBar(0, totalEsperado);
        barraProgreso.setValue(0);
        barraProgreso.setStringPainted(true);
        barraProgreso.setForeground(COLOR_PRODUCIDOS);
        barraProgreso.setBackground(new Color(44, 62, 80));
        barraProgreso.setFont(new Font("Consolas", Font.BOLD, 12));
        add(barraProgreso);

        lblEstado = new JLabel("En progreso...", SwingConstants.CENTER);
        lblEstado.setForeground(COLOR_TOTAL);
        lblEstado.setFont(new Font("Consolas", Font.BOLD, 13));
        add(lblEstado);
    }

    public synchronized void incrementarProducidos() {
        producidos++;
        final int p = producidos;
        SwingUtilities.invokeLater(() -> {
            lblProducidos.setText("Producidos: " + p + " / " + totalEsperado);
            barraProgreso.setValue(p);
            verificarFinalizacion();
        });
    }

    public synchronized void incrementarConsumidos() {
        consumidos++;
        final int c = consumidos;
        SwingUtilities.invokeLater(() -> {
            lblConsumidos.setText("Consumidos: " + c + " / " + totalEsperado);
            verificarFinalizacion();
        });
    }

    private void verificarFinalizacion() {
        if (consumidos >= totalEsperado) {
            lblEstado.setText("¡Todos los ítems procesados!");
            lblEstado.setForeground(COLOR_PRODUCIDOS);
            barraProgreso.setForeground(COLOR_PRODUCIDOS);
        }
    }
}