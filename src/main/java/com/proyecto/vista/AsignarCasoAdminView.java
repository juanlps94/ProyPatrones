package com.proyecto.vista;

import com.proyecto.controlador.AsignacionController;
import com.proyecto.dao.CasoDAO;
import com.proyecto.dao.UsuarioDAO;
import com.proyecto.modelo.Caso;
import com.proyecto.modelo.Usuario;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class AsignarCasoAdminView extends JFrame {

    private JTable tablaCasos;
    private JComboBox<Usuario> cbInvestigadores;
    private JButton btnReasignar;
    private DefaultTableModel modeloTabla;

    private AsignacionController controller;
    private CasoDAO casoDAO;
    private UsuarioDAO usuarioDAO;

    private List<Caso> listaCasos;

    public AsignarCasoAdminView() {

        controller = new AsignacionController();
        casoDAO = new CasoDAO();
        usuarioDAO = new UsuarioDAO();

        setTitle("Asignar / Reasignar Casos - ADMIN");
        setSize(700, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        initComponentes();
        cargarInvestigadores();
        cargarCasos();
    }

    private void initComponentes() {

        setLayout(new BorderLayout());

        modeloTabla = new DefaultTableModel(
                new String[]{"ID", "Título", "Estado"}, 0
        );

        tablaCasos = new JTable(modeloTabla);
        add(new JScrollPane(tablaCasos), BorderLayout.CENTER);

        JPanel panelInferior = new JPanel();

        cbInvestigadores = new JComboBox<>();

        btnReasignar = new JButton("Asignar / Reasignar");

        panelInferior.add(new JLabel("Investigador:"));
        panelInferior.add(cbInvestigadores);
        panelInferior.add(btnReasignar);

        add(panelInferior, BorderLayout.SOUTH);

        btnReasignar.addActionListener(e -> reasignar());
    }

    private void cargarInvestigadores() {

        List<Usuario> investigadores =
                usuarioDAO.listarUsuariosInvestigadores();

        cbInvestigadores.removeAllItems();

        for (Usuario u : investigadores) {
            cbInvestigadores.addItem(u);
        }
    }

    private void cargarCasos() {

        modeloTabla.setRowCount(0);

        listaCasos = casoDAO.listarCasos();

        for (Caso caso : listaCasos) {
            modeloTabla.addRow(new Object[]{
                    caso.getId(),
                    caso.getTitulo(),
                    caso.getEstado()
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

        Caso caso = listaCasos.get(filaSeleccionada);
        Usuario investigadorSeleccionado =
                (Usuario) cbInvestigadores.getSelectedItem();

        if (investigadorSeleccionado == null) {
            JOptionPane.showMessageDialog(this,
                    "Seleccione un investigador",
                    "Advertencia",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        controller.asignar(
                caso.getId(),
                investigadorSeleccionado.getId()
        );

        JOptionPane.showMessageDialog(this,
                "Caso asignado correctamente");

        cargarCasos();
    }
}
