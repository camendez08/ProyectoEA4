package com.mycompany.proyectoea4.vista;

import com.mycompany.proyectoea4.logica.CalculadoraDescuento;

import javax.swing.*;
import java.awt.*;

public class VentanaDescuento extends JFrame {

    private JTextField campoMonto;
    private JButton botonCalcular;
    private JTextArea areaResultado;
    private JPanel panelPrincipal;

    private CalculadoraDescuento servicio;

    public VentanaDescuento(CalculadoraDescuento servicio) {

        this.servicio = servicio;

        setTitle("Calculadora de Descuentos - EA4");
        setSize(500, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        crearComponentes();
    }

    private void crearComponentes() {

        panelPrincipal = new JPanel();
        panelPrincipal.setLayout(new BorderLayout(10, 10));

        JPanel panelEntrada = new JPanel();

        JLabel etiquetaMonto = new JLabel("Monto total:");

        campoMonto = new JTextField(15);

        botonCalcular = new JButton("Calcular Descuento");

        panelEntrada.add(etiquetaMonto);
        panelEntrada.add(campoMonto);
        panelEntrada.add(botonCalcular);

        areaResultado = new JTextArea();

        areaResultado.setEditable(false);
        areaResultado.setLineWrap(true);
        areaResultado.setWrapStyleWord(true);

        JScrollPane scroll = new JScrollPane(areaResultado);

        panelPrincipal.add(panelEntrada, BorderLayout.NORTH);
        panelPrincipal.add(scroll, BorderLayout.CENTER);

        add(panelPrincipal);

        botonCalcular.addActionListener(e -> calcularDescuento());
    }

    private void calcularDescuento() {

        try {

            double monto = Double.parseDouble(campoMonto.getText());

            if (monto < 0) {
                areaResultado.setText(
                        "Error: el monto no puede ser negativo."
                );
                return;
            }

            double totalFinal = servicio.calcularTotal(monto);

            areaResultado.setText(
                    "Monto ingresado: $" + String.format("%.2f", monto)
                    + "\nMonto final: $" + String.format("%.2f", totalFinal)
            );

        } catch (NumberFormatException e) {

            areaResultado.setText(
                    "Error: ingrese un monto numérico válido."
            );
        }
    }

    public void mostrarMensaje(String mensaje) {

        areaResultado.append("\n\n" + mensaje);
    }
}