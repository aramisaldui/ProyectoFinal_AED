package pe.tienda.servicio;

import pe.tienda.modelo.Cliente;

import java.util.ArrayList;
import java.util.List;

public class ClienteService {

    private List<Cliente> clientes;
    private int siguienteId = 1;

    public ClienteService() {
        clientes = new ArrayList<>();
    }

    public Cliente registrarCliente(String nombre, String dni, String telefono) {
        Cliente c = new Cliente(siguienteId, nombre, dni, telefono);
        clientes.add(c);
        siguienteId++;
        return c;
    }

    public List<Cliente> getClientes() {
        return clientes;
    }
}
