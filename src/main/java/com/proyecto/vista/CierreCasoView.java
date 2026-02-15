package com.proyecto.vista;

import com.proyecto.modelo.CasoInvestigacion;

import javax.swing.*;
import java.awt.*;

public class CierreCasoView extends JFrame {

    private CasoInvestigacion caso;

    public CierreCasoView(CasoInvestigacion caso) {

        this.caso = caso;

        setTitle("Cerrar Caso: " + caso.getNroExpediente());
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        initComponentes();
    }

    private void initComponentes() {

        setLayout(new BorderLayout());

        JTextArea txtObservaciones = new JTextArea(3,20);
        JTextArea txtConclusiones = new JTextArea(3,20);
        JTextArea txtRecomendaciones = new JTextArea(3,20);

        JPanel panel = new JPanel(new GridLayout(6,1));

        panel.add(new JLabel("Observaciones:"));
        panel.add(new JScrollPane(txtObservaciones));

        panel.add(new JLabel("Conclusiones:"));
        panel.add(new JScrollPane(txtConclusiones));

        panel.add(new JLabel("Recomendaciones:"));
        panel.add(new JScrollPane(txtRecomendaciones));

        JButton btnCerrar = new JButton("Cerrar Caso");

        add(panel, BorderLayout.CENTER);
        add(btnCerrar, BorderLayout.SOUTH);

        btnCerrar.addActionListener(e -> {

            if (txtObservaciones.getText().isEmpty() ||
                txtConclusiones.getText().isEmpty() ||
                txtRecomendaciones.getText().isEmpty()) {

                JOptionPane.showMessageDialog(this,
                        "Todos los campos son obligatorios");
                return;
            }

            caso.cambiarEstado(new com.proyecto.modelo.EstadoAsignado()); // luego pondremos EstadoCerrado real
            caso.actualizarFecha();

            JOptionPane.showMessageDialog(this,
                    "Caso cerrado correctamente");

            dispose();
        });
    }
}
