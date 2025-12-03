package pe.tienda.servicio;

import pe.tienda.modelo.Usuario;

import java.util.ArrayList;
import java.util.List;

public class UsuarioService {

    private List<Usuario> usuarios;

    public UsuarioService() {
        usuarios = new ArrayList<>();
        cargarUsuariosIniciales();
    }

    private void cargarUsuariosIniciales() {
        usuarios.add(new Usuario("carlos", "1234", "Carlos Quiroga"));
    }

    public Usuario validarLogin(String usuario, String password) {
        for (Usuario u : usuarios) {
            if (u.getUsuario().equals(usuario) &&
                u.getPassword().equals(password)) {
                return u;
            }
        }
        return null;
    }

    public Usuario registrarUsuario(String usuario, String password, String nombreCompleto) {
        Usuario nuevo = new Usuario(usuario, password, nombreCompleto);
        usuarios.add(nuevo);
        return nuevo;
    }

    public List<Usuario> getUsuarios() {
        return usuarios;
    }
}



