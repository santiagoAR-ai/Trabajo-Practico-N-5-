package gui;

import config.Configuracion;
import javax.swing.*;
import java.awt.*;


public class PanelBuffer extends JPanel {

    private static final Color COLOR_OCUPADA  = new Color(46, 204, 113);  // verde
    private static final Color COLOR_LIBRE    = new Color(52, 73, 94);    // gris oscuro
    private static final Color COLOR_TEXTO    = Color.WHITE;
    private static final Color COLOR_FONDO    = new Color(30, 39, 46);

    private final int[]     valores;
    private final boolean[] ocupadas;

    private final JLabel[] celdas;
    private final JLabel[] etiquetas;

    public PanelBuffer() {
        valores  = new int[Configuracion.BUFFER_SIZE];
        ocupadas = new boolean[Configuracion.BUFFER_SIZE];
        celdas   = new JLabel[Configuracion.BUFFER_SIZE];
        etiquetas = new JLabel[Configuracion.BUFFER_SIZE];

        setBackground(COLOR_FONDO);
        setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(52, 152, 219), 2),
                "Buffer Circular",
                javax.swing.border.TitledBorder.CENTER,
                javax.swing.border.TitledBorder.TOP,
                new Font("Consolas", Font.BOLD, 14),
                new Color(52, 152, 219)
        ));
        setLayout(new GridLayout(2, Configuracion.BUFFER_SIZE, 8, 8));
        setPreferredSize(new Dimension(500, 120));

        for (int i = 0; i < Configuracion.BUFFER_SIZE; i++) {
            etiquetas[i] = new JLabel("[" + i + "]", SwingConstants.CENTER);
            etiquetas[i].setForeground(new Color(149, 165, 166));
            etiquetas[i].setFont(new Font("Consolas", Font.PLAIN, 12));
            add(etiquetas[i]);
        }

        for (int i = 0; i < Configuracion.BUFFER_SIZE; i++) {
            celdas[i] = new JLabel("-", SwingConstants.CENTER);
            celdas[i].setOpaque(true);
            celdas[i].setBackground(COLOR_LIBRE);
            celdas[i].setForeground(COLOR_TEXTO);
            celdas[i].setFont(new Font("Consolas", Font.BOLD, 16));
            celdas[i].setBorder(BorderFactory.createLineBorder(new Color(44, 62, 80), 2));
            add(celdas[i]);
        }
    }

    public synchronized void ocupar(int posicion, int valor) {
        valores[posicion]  = valor;
        ocupadas[posicion] = true;
        SwingUtilities.invokeLater(() -> {
            celdas[posicion].setText(String.valueOf(valor));
            celdas[posicion].setBackground(COLOR_OCUPADA);
        });
    }

    public synchronized void liberar(int posicion) {
        ocupadas[posicion] = false;
        SwingUtilities.invokeLater(() -> {
            celdas[posicion].setText("-");
            celdas[posicion].setBackground(COLOR_LIBRE);
        });
    }
}