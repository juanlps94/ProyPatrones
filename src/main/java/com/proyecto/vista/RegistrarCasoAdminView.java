package com.proyecto.vista;

import com.proyecto.controlador.CasoController;
import com.proyecto.modelo.CasoInvestigacion;

import javax.swing.*;
import java.awt.*;

public class RegistrarCasoAdminView extends JFrame {

    private JTextField txtExpediente;
    private JComboBox<String> cbTipoCaso;
    private JComboBox<String> cbInvestigador;
    private JTextField txtTipoIrregularidad;
    private JTextField txtSubtipo;
    private JTextArea txtDescripcion;
    private JButton btnGuardar;

    private CasoController controller;

    public RegistrarCasoAdminView() {

        controller = new CasoController();

        setTitle("Registrar Caso - ADMIN");
        setSize(600, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        initComponentes();
    }

    private void initComponentes() {

        JPanel panel = new JPanel(new GridLayout(7,2,10,10));
        panel.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        panel.add(new JLabel("Nro Expediente:"));
        txtExpediente = new JTextField();
        panel.add(txtExpediente);

        panel.add(new JLabel("Tipo de Caso:"));
        cbTipoCaso = new JComboBox<>(new String[]{"Gestión", "Reclamo", "Caso"});
        panel.add(cbTipoCaso);

        panel.add(new JLabel("Investigador:"));
        cbInvestigador = new JComboBox<>(new String[]{"Investigador1", "Investigador2"});
        panel.add(cbInvestigador);

        panel.add(new JLabel("Tipo Irregularidad:"));
        txtTipoIrregularidad = new JTextField();
        panel.add(txtTipoIrregularidad);

        panel.add(new JLabel("Subtipo Irregularidad:"));
        txtSubtipo = new JTextField();
        panel.add(txtSubtipo);

        panel.add(new JLabel("Descripción:"));
        txtDescripcion = new JTextArea(3,20);
        panel.add(new JScrollPane(txtDescripcion));

        btnGuardar = new JButton("Guardar Caso");
        panel.add(new JLabel());
        panel.add(btnGuardar);

        add(panel);

        btnGuardar.addActionListener(e -> guardarCaso());
    }

    private void guardarCaso() {

        try {

            CasoInvestigacion caso = controller.registrarCaso(
                    (String) cbTipoCaso.getSelectedItem(),
                    txtExpediente.getText(),
                    (String) cbInvestigador.getSelectedItem(),
                    txtTipoIrregularidad.getText(),
                    txtSubtipo.getText(),
                    txtDescripcion.getText()
            );

            JOptionPane.showMessageDialog(this,
                    "Caso registrado correctamente\nEstado: " + caso.getEstadoNombre());

            limpiarCampos();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Error al registrar caso",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void limpiarCampos() {
        txtExpediente.setText("");
        txtTipoIrregularidad.setText("");
        txtSubtipo.setText("");
        txtDescripcion.setText("");
    }
}
