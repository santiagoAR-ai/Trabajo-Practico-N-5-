package gui;

import config.Configuracion;
import javax.swing.*;
import java.awt.*;

public class VentanaPrincipal extends JFrame {

    private final PanelBuffer     panelBuffer;
    private final PanelActores    panelActores;
    private final PanelContadores panelContadores;

    private static final Color COLOR_FONDO = new Color(30, 39, 46);

    public VentanaPrincipal() {
        super(Configuracion.TITULO_VENTANA);

        panelBuffer     = new PanelBuffer();
        panelActores    = new PanelActores();
        panelContadores = new PanelContadores();

        configurarVentana();
        construirLayout();
    }

    private void configurarVentana() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        getContentPane().setBackground(COLOR_FONDO);
    }

    private void construirLayout() {
        setLayout(new BorderLayout(10, 10));

        JPanel superior = new JPanel(new FlowLayout(FlowLayout.CENTER));
        superior.setBackground(COLOR_FONDO);
        superior.add(panelBuffer);
        add(superior, BorderLayout.NORTH);

        JPanel central = new JPanel(new BorderLayout());
        central.setBackground(COLOR_FONDO);
        central.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
        central.add(panelActores, BorderLayout.CENTER);
        add(central, BorderLayout.CENTER);

        JPanel inferior = new JPanel(new FlowLayout(FlowLayout.CENTER));
        inferior.setBackground(COLOR_FONDO);
        inferior.add(panelContadores);
        panelContadores.setPreferredSize(new Dimension(500, 140));
        inferior.add(panelContadores);
        add(inferior, BorderLayout.SOUTH);

        pack();
        setLocationRelativeTo(null); // centrar en pantalla
    }


    public PanelBuffer getPanelBuffer() {
        return panelBuffer;
    }

    public PanelActores getPanelActores() {
        return panelActores;
    }

    public PanelContadores getPanelContadores() {
        return panelContadores;
    }
}