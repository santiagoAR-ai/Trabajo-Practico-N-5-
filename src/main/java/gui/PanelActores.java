package gui;

import config.Configuracion;
import javax.swing.*;
import java.awt.*;

public class PanelActores extends JPanel {

    public static final String ESTADO_ESPERANDO_ESPACIO = "Esperando espacio...";
    public static final String ESTADO_ESPERANDO_ITEM    = "Esperando ítem...";
    public static final String ESTADO_PRODUCIENDO       = "Produciendo...";
    public static final String ESTADO_CONSUMIENDO       = "Consumiendo...";
    public static final String ESTADO_FINALIZADO        = "Finalizado";

    private static final Color COLOR_ESPERANDO  = new Color(230, 126, 34);   // naranja
    private static final Color COLOR_ACTIVO     = new Color(46, 204, 113);   // verde
    private static final Color COLOR_FINALIZADO = new Color(149, 165, 166);  // gris
    private static final Color COLOR_FONDO      = new Color(30, 39, 46);

    private final JLabel[] estadosProductores;
    private final JLabel[] estadosConsumidores;

    public PanelActores() {
        estadosProductores = new JLabel[Configuracion.NUM_PRODUCTORES];
        estadosConsumidores = new JLabel[Configuracion.NUM_CONSUMIDORES];

        setBackground(COLOR_FONDO);
        setLayout(new GridLayout(1, 2, 10, 0));

        add(construirPanel("Productores", estadosProductores, Configuracion.NUM_PRODUCTORES, "Productor"));
        add(construirPanel("Consumidores", estadosConsumidores, Configuracion.NUM_CONSUMIDORES, "Consumidor"));
    }

    private JPanel construirPanel(String titulo, JLabel[] etiquetas, int cantidad, String prefijo) {
        JPanel panel = new JPanel();
        panel.setBackground(COLOR_FONDO);
        panel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(52, 152, 219), 2),
                titulo,
                javax.swing.border.TitledBorder.CENTER,
                javax.swing.border.TitledBorder.TOP,
                new Font("Consolas", Font.BOLD, 13),
                new Color(52, 152, 219)
        ));
        panel.setLayout(new GridLayout(cantidad, 2, 6, 6));

        for (int i = 0; i < cantidad; i++) {
            JLabel nombre = new JLabel(prefijo + " " + (i + 1), SwingConstants.RIGHT);
            nombre.setForeground(Color.WHITE);
            nombre.setFont(new Font("Consolas", Font.BOLD, 13));
            panel.add(nombre);

            etiquetas[i] = new JLabel("Iniciando...", SwingConstants.LEFT);
            etiquetas[i].setForeground(COLOR_ESPERANDO);
            etiquetas[i].setFont(new Font("Consolas", Font.PLAIN, 12));
            panel.add(etiquetas[i]);
        }

        return panel;
    }

    public void actualizarProductor(int id, String estado) {
        SwingUtilities.invokeLater(() -> {
            estadosProductores[id - 1].setText(estado);
            estadosProductores[id - 1].setForeground(colorPorEstado(estado));
        });
    }

    public void actualizarConsumidor(int id, String estado) {
        SwingUtilities.invokeLater(() -> {
            estadosConsumidores[id - 1].setText(estado);
            estadosConsumidores[id - 1].setForeground(colorPorEstado(estado));
        });
    }

    private Color colorPorEstado(String estado) {
        return switch (estado) {
            case ESTADO_PRODUCIENDO, ESTADO_CONSUMIENDO -> COLOR_ACTIVO;
            case ESTADO_FINALIZADO                      -> COLOR_FINALIZADO;
            default                                     -> COLOR_ESPERANDO;
        };
    }
}