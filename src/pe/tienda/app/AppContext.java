package pe.tienda.app;

import pe.tienda.servicio.*;

public class AppContext {

    private final CatalogoService catalogoService;
    private final ClienteService clienteService;
    private final PedidoService pedidoService;
    private final DeliveryService deliveryService;
    private final UsuarioService usuarioService;
    private final VentaService ventaService;

    public AppContext() {
        this.catalogoService = new CatalogoService();
        this.clienteService = new ClienteService();
        this.pedidoService = new PedidoService();
        this.deliveryService = new DeliveryService();
        this.usuarioService = new UsuarioService();
        this.ventaService = new VentaService();
    }

    public CatalogoService getCatalogoService() { return catalogoService; }
    public ClienteService getClienteService() { return clienteService; }
    public PedidoService getPedidoService() { return pedidoService; }
    public DeliveryService getDeliveryService() { return deliveryService; }
    public UsuarioService getUsuarioService() { return usuarioService; }
    public VentaService getVentaService() { return ventaService; }
}


