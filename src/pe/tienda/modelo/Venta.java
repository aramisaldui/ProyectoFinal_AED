package pe.tienda.modelo;

import java.time.LocalDateTime;

public class Venta {

    private int id;
    private Pedido pedido;
    private TipoComprobante tipoComprobante;
    private Usuario mesero;
    private LocalDateTime fechaHora;
    
    // NUEVO CAMPO
    private TipoPago tipoPago;

    public Venta(int id, Pedido pedido, TipoComprobante tipoComprobante, 
                 Usuario mesero, TipoPago tipoPago) {
        this.id = id;
        this.pedido = pedido;
        this.tipoComprobante = tipoComprobante;
        this.mesero = mesero;
        this.tipoPago = tipoPago;
        this.fechaHora = LocalDateTime.now();
    }

    public int getId() { return id; }
    public Pedido getPedido() { return pedido; }
    public TipoComprobante getTipoComprobante() { return tipoComprobante; }
    public Usuario getMesero() { return mesero; }
    public LocalDateTime getFechaHora() { return fechaHora; }
    public TipoPago getTipoPago() { return tipoPago; } // Nuevo getter

    public double getTotal() {
        return pedido.getTotal();
    }
}

