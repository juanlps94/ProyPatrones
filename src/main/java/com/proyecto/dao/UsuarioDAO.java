package com.proyecto.dao;

import com.proyecto.modelo.Usuario;

public class UsuarioDAO {

    // Simulación de usuarios en memoria
    public Usuario autenticar(String username, String password) {

        if(username.equals("admin") && password.equals("123")) {
            return new Usuario("admin", "123", "ADMIN");
        }

        if(username.equals("investigador") && password.equals("123")) {
            return new Usuario("investigador", "123", "INVESTIGADOR");
        }

        return null;
    }
}
