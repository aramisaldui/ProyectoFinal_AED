package pe.tienda.modelo;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Pedido {

    private int id;
    private Cliente cliente;
    private Usuario mesero;
    private List<ItemPedido> items;

    // Nuevo: fecha y estado
    private LocalDateTime fechaHora;
    private EstadoPedido estado;

    public Pedido(int id, Cliente cliente, Usuario mesero) {
        this.id = id;
        this.cliente = cliente;
        this.mesero = mesero;
        this.items = new ArrayList<>();
        this.fechaHora = LocalDateTime.now();
        this.estado = EstadoPedido.PENDIENTE;
    }

    public int getId() {
        return id;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Usuario getMesero() {
        return mesero;
    }

    public List<ItemPedido> getItems() {
        return items;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    public EstadoPedido getEstado() {
        return estado;
    }

    public boolean isCerrado() {
        return estado == EstadoPedido.CERRADO;
    }

    public void agregarItem(ItemPedido item) {
        items.add(item);
    }

    public double getTotal() {
        double total = 0;
        for (ItemPedido item : items) {
            total += item.getSubtotal();
        }
        return total;
    }

    public void cerrar() {
        this.estado = EstadoPedido.CERRADO;
    }
}
