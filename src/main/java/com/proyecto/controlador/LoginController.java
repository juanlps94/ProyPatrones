package com.proyecto.controlador;

import com.proyecto.dao.UsuarioDAO;
import com.proyecto.modelo.Usuario;

public class LoginController {

    private UsuarioDAO usuarioDAO;

    public LoginController() {
        usuarioDAO = new UsuarioDAO();
    }

    public Usuario login(String username, String password) {
        return usuarioDAO.autenticar(username, password);
    }
}
