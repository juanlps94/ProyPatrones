package com.proyecto.vista;

import com.proyecto.modelo.CasoInvestigacion;

import javax.swing.*;
import java.awt.*;

public class SeguimientoView extends JFrame {

    private CasoInvestigacion caso;

    public SeguimientoView(CasoInvestigacion caso) {

        this.caso = caso;

        setTitle("Seguimiento Caso: " + caso.getNroExpediente());
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        initComponentes();
    }

    private void initComponentes() {

        setLayout(new BorderLayout());

        JTextArea txtActividad = new JTextArea(5,20);
        JTextField txtPersonas = new JTextField();
        JTextField txtMonto = new JTextField();

        JPanel panel = new JPanel(new GridLayout(6,1));

        panel.add(new JLabel("Actividad Realizada:"));
        panel.add(new JScrollPane(txtActividad));

        panel.add(new JLabel("Personas Involucradas:"));
        panel.add(txtPersonas);

        panel.add(new JLabel("Monto Expuesto:"));
        panel.add(txtMonto);

        JButton btnGuardar = new JButton("Guardar Seguimiento");

        add(panel, BorderLayout.CENTER);
        add(btnGuardar, BorderLayout.SOUTH);

        btnGuardar.addActionListener(e -> {

            caso.actualizarFecha();

            JOptionPane.showMessageDialog(this,
                    "Seguimiento registrado correctamente");

            dispose();
        });
    }
}
