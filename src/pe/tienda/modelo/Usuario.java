
package pe.tienda.modelo;

/**
 *
 * @author diego
 */
public class Usuario {

    private String usuario;        // ej: "carlos"
    private String password;       // ej: "1234"
    private String nombreCompleto; // ej: "Carlos Quiroga"

    public Usuario(String usuario, String password, String nombreCompleto) {
        this.usuario = usuario;
        this.password = password;
        this.nombreCompleto = nombreCompleto;
    }

    public String getUsuario() {
        return usuario;
    }

    public String getPassword() {
        return password;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }
}

