package com.proyecto.vista;

import com.proyecto.controlador.AsignacionController;
import com.proyecto.modelo.CasoInvestigacion;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class AsignarCasoAdminView extends JFrame {

    private JTable tablaCasos;
    private JComboBox<String> cbInvestigadores;
    private JButton btnReasignar;
    private DefaultTableModel modeloTabla;

    private AsignacionController controller;
    private List<CasoInvestigacion> listaCasos;

    public AsignarCasoAdminView() {

        controller = new AsignacionController();

        setTitle("Asignar / Reasignar Casos - ADMIN");
        setSize(700, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        initComponentes();
        cargarCasos();
    }

    private void initComponentes() {

        setLayout(new BorderLayout());

        // Tabla
        modeloTabla = new DefaultTableModel(
                new String[]{"Expediente", "Investigador", "Estado"}, 0
        );

        tablaCasos = new JTable(modeloTabla);
        add(new JScrollPane(tablaCasos), BorderLayout.CENTER);

        // Panel inferior
        JPanel panelInferior = new JPanel();

        cbInvestigadores = new JComboBox<>(new String[]{
                "Investigador1",
                "Investigador2",
                "Investigador3"
        });

        btnReasignar = new JButton("Reasignar");

        panelInferior.add(new JLabel("Nuevo Investigador:"));
        panelInferior.add(cbInvestigadores);
        panelInferior.add(btnReasignar);

        add(panelInferior, BorderLayout.SOUTH);

        btnReasignar.addActionListener(e -> reasignar());
    }

    private void cargarCasos() {

        modeloTabla.setRowCount(0);

        listaCasos = controller.obtenerCasos();

        for (CasoInvestigacion caso : listaCasos) {
            modeloTabla.addRow(new Object[]{
                    caso.getNroExpediente(),
                    caso.getInvestigador(),
                    caso.getEstadoNombre()
            });
        }
    }

    private void reasignar() {

        int filaSeleccionada = tablaCasos.getSelectedRow();

        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(this,
                    "Seleccione un caso",
                    "Advertencia",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        CasoInvestigacion caso = listaCasos.get(filaSeleccionada);

        String nuevoInvestigador =
                (String) cbInvestigadores.getSelectedItem();

        controller.reasignarCaso(caso, nuevoInvestigador);

        JOptionPane.showMessageDialog(this,
                "Caso reasignado correctamente");

        cargarCasos();
    }
}
    
