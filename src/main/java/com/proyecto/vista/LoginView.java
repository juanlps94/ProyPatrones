package com.proyecto.vista;

import com.proyecto.controlador.LoginController;
import com.proyecto.modelo.Usuario;

import javax.swing.*;
import java.awt.*;

public class LoginView extends JFrame {

    private JTextField txtUsuario;
    private JPasswordField txtPassword;
    private JButton btnLogin;

    private LoginController controller;

    public LoginView() {
        controller = new LoginController();

        setTitle("Sistema de Gestión de Casos - Login");
        setSize(400, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        initComponentes();
    }

    private void initComponentes() {

        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        panel.add(new JLabel("Usuario:"));
        txtUsuario = new JTextField();
        panel.add(txtUsuario);

        panel.add(new JLabel("Contraseña:"));
        txtPassword = new JPasswordField();
        panel.add(txtPassword);

        btnLogin = new JButton("Iniciar Sesión");
        panel.add(new JLabel());
        panel.add(btnLogin);

        add(panel, BorderLayout.CENTER);

        btnLogin.addActionListener(e -> autenticar());
    }

    private void autenticar() {

    String username = txtUsuario.getText();
    String password = new String(txtPassword.getPassword());

    LoginController controller = new LoginController();
    Usuario usuario = controller.login(username, password);

    if (usuario != null) {
        JOptionPane.showMessageDialog(this, "Login exitoso");
        new MainView(usuario).setVisible(true);
        this.dispose();
    } else {
        JOptionPane.showMessageDialog(this, "Credenciales incorrectas");
    }
}

}
