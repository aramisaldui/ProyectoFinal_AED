package pe.tienda.vista;

import pe.tienda.app.AppContext;
import pe.tienda.modelo.*;
import pe.tienda.servicio.CatalogoService;
import pe.tienda.servicio.ClienteService;
import pe.tienda.servicio.PedidoService;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class NuevoPedidoFrame extends AbstractProductosFrame {

    private AppContext context;

    private PedidoService pedidoService;
    private ClienteService clienteService;
    private Usuario mesero;

    // Componentes propios de este frame
    private JComboBox<Cliente> cbClientes;
    private JButton btnNuevoCliente;

    private JButton btnAgregar;           // usa agregarProductoComun()
    private JButton btnGuardarPedido;
    private JButton btnEliminarItem;      // usa eliminarProductoSeleccionadoComun()
    private JButton btnEliminarComanda;   // usa eliminarComandaComun()
    private JLabel lblTotal;

    public NuevoPedidoFrame(AppContext context, Usuario mesero) {
        // pasamos el CatalogoService a la clase base
        super(context.getCatalogoService());

        this.context = context;
        this.mesero = mesero;

        this.pedidoService = context.getPedidoService();
        this.clienteService = context.getClienteService();

        initComponents();
    }

    private void initComponents() {

        setTitle("Nuevo Pedido - Mesero: " + mesero.getNombreCompleto());
        setSize(700, 500);
        setLocationRelativeTo(null);
        getContentPane().setLayout(new BorderLayout());

        // -------------------------
        // PANEL SUPERIOR: CLIENTE
        // -------------------------
        JPanel panelCliente = new JPanel();
        panelCliente.setBorder(BorderFactory.createTitledBorder("Cliente"));
        panelCliente.setLayout(new FlowLayout(FlowLayout.LEFT)); // alineado a la izquierda

        cbClientes = new JComboBox<>(clienteService.getClientes().toArray(new Cliente[0]));
        cbClientes.setPreferredSize(new Dimension(220, 25)); // para que se vea el nombre

        btnNuevoCliente = new JButton("Registrar Cliente");
        btnNuevoCliente.addActionListener(e -> registrarNuevoCliente());

        panelCliente.add(new JLabel("Cliente:"));
        panelCliente.add(cbClientes);
        panelCliente.add(btnNuevoCliente);

        getContentPane().add(panelCliente, BorderLayout.NORTH);

        // -------------------------
        // PANEL CENTRO: PRODUCTOS + TABLA
        // -------------------------
        JPanel panelCentro = new JPanel();
        panelCentro.setLayout(new BorderLayout());

        // ----- PANEL PRODUCTOS (arriba del centro)
        JPanel panelProductos = new JPanel(new GridLayout(2, 4, 10, 10));
        panelProductos.setBorder(BorderFactory.createTitledBorder("Agregar Producto"));

        cbCategoria = new JComboBox<>(catalogoService.getCategorias().toArray(new Categoria[0]));
        cbProducto = new JComboBox<>();

        txtCantidad = new JTextField("1");
        txtCantidad.setEnabled(false); // la cantidad se maneja con clics

        btnAgregar = new JButton("Agregar");

        cbCategoria.addActionListener(e -> cargarProductosPorCategoriaComun());
        cargarProductosPorCategoriaComun(); // inicial

        btnAgregar.addActionListener(e -> agregarProductoComun());

        panelProductos.add(new JLabel("Categoría:"));
        panelProductos.add(cbCategoria);

        panelProductos.add(new JLabel("Producto:"));
        panelProductos.add(cbProducto);

        panelProductos.add(new JLabel("Cantidad:"));
        panelProductos.add(txtCantidad);

        panelProductos.add(new JLabel());
        panelProductos.add(btnAgregar);

        panelCentro.add(panelProductos, BorderLayout.NORTH);

        // ----- PANEL TABLA (ocupa el resto)
        initModeloTabla();
        tablaDetalle = new JTable(modeloTabla);

        // Alinear columnas numéricas
        DefaultTableCellRenderer centro = new DefaultTableCellRenderer();
        centro.setHorizontalAlignment(SwingConstants.CENTER);

        DefaultTableCellRenderer derecha = new DefaultTableCellRenderer();
        derecha.setHorizontalAlignment(SwingConstants.RIGHT);

        tablaDetalle.getColumnModel().getColumn(1).setCellRenderer(centro);   // Cantidad
        tablaDetalle.getColumnModel().getColumn(2).setCellRenderer(derecha);  // Precio
        tablaDetalle.getColumnModel().getColumn(3).setCellRenderer(derecha);  // Subtotal

        JPanel panelTabla = new JPanel(new BorderLayout());
        panelTabla.setBorder(BorderFactory.createTitledBorder("Detalle del Pedido"));
        panelTabla.add(new JScrollPane(tablaDetalle), BorderLayout.CENTER);

        lblTotal = new JLabel("TOTAL: S/ 0.00");
        lblTotal.setFont(lblTotal.getFont().deriveFont(Font.BOLD, lblTotal.getFont().getSize() + 2));

        btnGuardarPedido = new JButton("ENVIAR A COCINA");
        btnGuardarPedido.addActionListener(e -> guardarPedido());

        btnEliminarItem = new JButton("Eliminar producto");
        btnEliminarItem.addActionListener(e -> eliminarProductoSeleccionadoComun());

        btnEliminarComanda = new JButton("Eliminar comanda");
        btnEliminarComanda.addActionListener(e -> eliminarComandaComun());

        JPanel panelAbajo = new JPanel(new BorderLayout());
        panelAbajo.add(lblTotal, BorderLayout.WEST);

        JPanel panelBotonesDerecha = new JPanel(new FlowLayout(FlowLayout.RIGHT, 5, 0));
        panelBotonesDerecha.add(btnEliminarItem);
        panelBotonesDerecha.add(btnEliminarComanda);
        panelBotonesDerecha.add(btnGuardarPedido);

        panelAbajo.add(panelBotonesDerecha, BorderLayout.EAST);

        panelTabla.add(panelAbajo, BorderLayout.SOUTH);

        panelCentro.add(panelTabla, BorderLayout.CENTER);

        getContentPane().add(panelCentro, BorderLayout.CENTER);
    }

    // =============================
    // IMPLEMENTACIÓN DEL HOOK
    // =============================
    @Override
    protected void onDetalleActualizado() {
        actualizarTotal();
    }

    // =============================
    // MÉTODOS PROPIOS
    // =============================

    private boolean esNumero(String texto) {
        return texto != null && texto.matches("\\d+");
    }

    private void registrarNuevoCliente() {
        String nombre = JOptionPane.showInputDialog(this, "Nombre:");
        if (nombre == null || nombre.trim().isEmpty()) return;

        String dni = JOptionPane.showInputDialog(this, "DNI (8 dígitos, opcional):");
        if (dni == null) dni = "";
        dni = dni.trim();
        if (!dni.isEmpty() && !dni.matches("\\d{8}")) {
            JOptionPane.showMessageDialog(this,
                    "El DNI debe tener exactamente 8 dígitos numéricos.",
                    "DNI inválido",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        String telefono = JOptionPane.showInputDialog(this, "Teléfono (solo números, opcional):");
        if (telefono == null) telefono = "";
        telefono = telefono.trim();
        if (!telefono.isEmpty() && !esNumero(telefono)) {
            JOptionPane.showMessageDialog(this,
                    "El teléfono debe contener solo números.",
                    "Teléfono inválido",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        Cliente nuevo = clienteService.registrarCliente(nombre.trim(), dni, telefono);
        cbClientes.addItem(nuevo);
        cbClientes.setSelectedItem(nuevo);
    }

    private void actualizarTotal() {
        double total = 0;
        for (int i = 0; i < modeloTabla.getRowCount(); i++) {
            Object valor = modeloTabla.getValueAt(i, 3);
            double sub = Double.parseDouble(valor.toString());
            total += sub;
        }
        lblTotal.setText(String.format("TOTAL: S/ %.2f", total));
    }

    private void guardarPedido() {

        if (modeloTabla.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this, "No hay productos en el pedido.");
            return;
        }

        Cliente cliente = (Cliente) cbClientes.getSelectedItem();
        if (cliente == null) {
            JOptionPane.showMessageDialog(this, "Seleccione o registre un cliente.");
            return;
        }

        Pedido pedido = pedidoService.crearPedido(cliente, mesero);

        for (int i = 0; i < modeloTabla.getRowCount(); i++) {

            String nombreProd = modeloTabla.getValueAt(i, 0).toString();
            int cantidad = Integer.parseInt(modeloTabla.getValueAt(i, 1).toString());

            Producto prod = catalogoService.buscarProductoPorNombre(nombreProd);
            if (prod != null) {
                pedido.agregarItem(new ItemPedido(prod, cantidad));
            }
        }

        JOptionPane.showMessageDialog(this,
                "Pedido enviado a cocina correctamente.\nN° Pedido: " + pedido.getId(),
                "OK",
                JOptionPane.INFORMATION_MESSAGE);

        dispose();
    }
}






