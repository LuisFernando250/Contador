package com.mycompany.contador;

import java.awt.*;
import java.awt.event.*;

public class Contador {

    public static void main(String[] args) {
        EventQueue.invokeLater(Contador::crearYMostrar);
    }

    private static void crearYMostrar() {
        Frame marco = new Frame("Contador - Peacemaker");
        marco.setSize(420, 320);
        marco.setLocationByPlatform(true);
        marco.setLayout(new BorderLayout());

        Panel fondo = new FondoPeacemaker();
        fondo.setLayout(new FlowLayout(FlowLayout.CENTER, 16, 16));
        marco.add(fondo, BorderLayout.CENTER);

        Font fuenteTitulo   = new Font("SansSerif", Font.BOLD, 18);
        Font fuenteContador = new Font("SansSerif", Font.BOLD, 40);
        Font fuenteBoton    = new Font("SansSerif", Font.BOLD, 14);

        Panel tarjeta = new Tarjeta(new GridLayout(3, 1, 0, 12));
        tarjeta.setPreferredSize(new Dimension(360, 220));
        fondo.add(tarjeta);

        Label titulo = new Label("Contador", Label.CENTER);
        titulo.setFont(fuenteTitulo);

        Label etiquetaContador = new Label("0", Label.CENTER);
        etiquetaContador.setFont(fuenteContador);
        etiquetaContador.setForeground(new Color(27, 43, 79));

        Panel filaBotones = new Panel(new FlowLayout(FlowLayout.CENTER, 10, 0));

        Button botonMenos = new Button("−");
        botonMenos.setFont(fuenteBoton);
        botonMenos.setBackground(new Color(27, 43, 79));
        botonMenos.setForeground(Color.WHITE);
        botonMenos.setPreferredSize(new Dimension(90, 40));

        Button botonReiniciar = new Button("Reset");
        botonReiniciar.setFont(fuenteBoton);
        botonReiniciar.setBackground(new Color(234, 185, 62));
        botonReiniciar.setForeground(Color.BLACK);
        botonReiniciar.setPreferredSize(new Dimension(90, 40));

        Button botonMas = new Button("+");
        botonMas.setFont(fuenteBoton);
        botonMas.setBackground(new Color(193, 39, 45));
        botonMas.setForeground(Color.WHITE);
        botonMas.setPreferredSize(new Dimension(90, 40));

        filaBotones.add(botonMenos);
        filaBotones.add(botonReiniciar);
        filaBotones.add(botonMas);

        tarjeta.add(titulo);
        tarjeta.add(etiquetaContador);
        tarjeta.add(filaBotones);

        final int[] contador = {0};
        Runnable actualizar = () -> etiquetaContador.setText(String.valueOf(contador[0]));

        botonMas.addActionListener(e -> { contador[0]++; actualizar.run(); });
        botonMenos.addActionListener(e -> { contador[0]--; actualizar.run(); });
        botonReiniciar.addActionListener(e -> { contador[0] = 0; actualizar.run(); });

        marco.addWindowListener(new WindowAdapter() {
            @Override public void windowClosing(WindowEvent e) {
                marco.dispose();
                System.exit(0);
            }
        });

        marco.setVisible(true);
    }
}

class FondoPeacemaker extends Panel {
    private final Color azul   = new Color(27, 43, 79);
    private final Color rojo   = new Color(193, 39, 45);
    private final Color dorado = new Color(234, 185, 62);

    @Override public void update(Graphics g) { paint(g); }

    @Override public void paint(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        int w = getWidth(), h = getHeight();

        GradientPaint gradiente = new GradientPaint(0, 0, azul, 0, h, rojo);
        g2.setPaint(gradiente);
        g2.fillRect(0, 0, w, h);

        g2.setColor(new Color(dorado.getRed(), dorado.getGreen(), dorado.getBlue(), 200));
        g2.fillRect(0, (int)(h * 0.78), w, (int)(h * 0.12));

        g2.dispose();
        super.paint(g);
    }
}

class Tarjeta extends Panel {
    public Tarjeta(LayoutManager layout) { super(layout); }

    @Override public void update(Graphics g) { paint(g); }

    @Override public void paint(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int w = getWidth(), h = getHeight();
        int r = 18;

        g2.setColor(new Color(0, 0, 0, 40));
        g2.fillRoundRect(4, 6, w - 8, h - 8, r * 2, r * 2);

        g2.setColor(new Color(255, 255, 255, 235));
        g2.fillRoundRect(0, 0, w - 8, h - 8, r * 2, r * 2);

        g2.setColor(new Color(0, 0, 0, 60));
        g2.drawRoundRect(0, 0, w - 8, h - 8, r * 2, r * 2);

        g2.dispose();
        super.paint(g);
    }
}
