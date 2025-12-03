package pe.tienda.servicio;

import pe.tienda.modelo.*;

import java.util.ArrayList;
import java.util.List;

public class PedidoService {

    private List<Pedido> pedidos;
    private int siguienteId = 1;

    public PedidoService() {
        pedidos = new ArrayList<>();
    }

    public Pedido crearPedido(Cliente cliente, Usuario mesero) {
        Pedido p = new Pedido(siguienteId, cliente, mesero);
        pedidos.add(p);
        siguienteId++;
        return p;
    }

    public List<Pedido> getPedidosPendientes() {
        List<Pedido> lista = new ArrayList<>();
        for (Pedido p : pedidos) {
            if (!p.isCerrado()) lista.add(p);
        }
        return lista;
    }
}

