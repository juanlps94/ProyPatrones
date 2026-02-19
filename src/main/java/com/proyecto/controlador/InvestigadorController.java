package com.proyecto.controlador;

import com.proyecto.dao.UsuarioDAO;
import com.proyecto.modelo.CasoInvestigacion;
import com.proyecto.modelo.Usuario;

import java.util.List;

public class InvestigadorController {

    private UsuarioDAO usuarioDAO;

    public InvestigadorController() {
        usuarioDAO = new UsuarioDAO();
    }

    public List<Usuario> obtenerInvestigadores() {
        return usuarioDAO.listarUsuariosInvestigadores();
    }

    public void crearInvestigador(String nombre,
                                  String username,
                                  String password) {

        usuarioDAO.crearUsuario(nombre, username, password, "INVESTIGADOR");
    }

    public List<CasoInvestigacion> obtenerMisCasos(String username) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'obtenerMisCasos'");
    }
}
