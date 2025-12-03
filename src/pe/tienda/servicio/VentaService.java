package pe.tienda.servicio;

import pe.tienda.modelo.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class VentaService {

    private List<Venta> ventas = new ArrayList<>();
    private int siguienteId = 1;

    // Actualizado con TipoPago
    public Venta registrarVenta(Pedido pedido, TipoComprobante tipo, Usuario mesero, TipoPago tipoPago) {
        Venta v = new Venta(siguienteId++, pedido, tipo, mesero, tipoPago);
        ventas.add(v);
        return v;
    }

    // NUEVO: Método para convertir un Delivery finalizado en una Venta para el reporte
    public void registrarVentaDeDelivery(Delivery d, Usuario mesero, TipoPago pago) {
        // 1. Creamos un cliente "dummy" basado en los datos del delivery
        Cliente clienteDelivery = new Cliente(0, d.getNombreCliente() + " (Delivery)", d.getDni(), d.getTelefono());
        
        // 2. Creamos un pedido "dummy" cerrado
        Pedido pedidoDelivery = new Pedido(0, clienteDelivery, mesero);
        
        // 3. Agregamos un item único que representa el total del delivery
        // (Ya que el detalle se limpió, registramos el "Pack Delivery" por el precio total)
        Producto prodRef = new Producto(0, "Pack Delivery (" + d.getPlataforma() + ")", null, d.getTotal());
        pedidoDelivery.agregarItem(new ItemPedido(prodRef, 1));
        pedidoDelivery.cerrar();

        // 4. Registramos la venta como Boleta Simple por defecto para deliveries
        registrarVenta(pedidoDelivery, TipoComprobante.BOLETA_SIMPLE, mesero, pago);
    }

    public List<Venta> getVentas() { return ventas; }

    public List<Venta> getVentasPorDia(LocalDate fecha) {
        return ventas.stream()
                .filter(v -> v.getFechaHora().toLocalDate().equals(fecha))
                .collect(Collectors.toList());
    }

    public List<Venta> getVentasPorMesero(Usuario mesero) {
        // Asegurate de tener el equals() en tu clase Usuario
        return ventas.stream()
                .filter(v -> v.getMesero().getUsuario().equals(mesero.getUsuario()))
                .collect(Collectors.toList());
    }
}

