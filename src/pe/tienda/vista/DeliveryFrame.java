package pe.tienda.vista;

import pe.tienda.app.AppContext;
import pe.tienda.modelo.*;
import pe.tienda.servicio.DeliveryService;
import pe.tienda.servicio.VentaService;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class DeliveryFrame extends AbstractProductosFrame {

    private AppContext context;
    private Usuario mesero;
    private DeliveryService deliveryService;
    private VentaService ventaService; // Necesitamos esto para reportar la venta
    private MainFrame mainFrame;

    // Campos
    private JComboBox<String> cbPlataforma;
    private JTextField txtNombre, txtDni, txtTelefono, txtDireccion;
    private JLabel lblTiempoEstimado;
    
    // Botones
    private JButton btnAgregarProducto, btnAgregarDelivery, btnEliminarProducto;
    private JButton btnLimpiarComanda, btnEntregado, btnVolver;
    private JTable tablaPendientes;
    private DefaultTableModel modeloPendientes;
    
    private final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public DeliveryFrame(AppContext context, Usuario mesero, MainFrame mainFrame) {
        super(context.getCatalogoService());
        this.context = context;
        this.mesero = mesero;
        this.deliveryService = context.getDeliveryService();
        this.ventaService = context.getVentaService(); // init
        this.mainFrame = mainFrame;

        initComponents();
        actualizarTablaPendientes();
    }

    private void initComponents() {
        setTitle("Delivery - Mesero: " + mesero.getNombreCompleto());
        setSize(950, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setLayout(new BorderLayout());

        // --- PANEL DATOS ---
        JPanel panelForm = new JPanel(new GridBagLayout());
        panelForm.setBorder(BorderFactory.createTitledBorder("Registrar Delivery"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4, 4, 4, 4); gbc.anchor = GridBagConstraints.WEST;

        cbPlataforma = new JComboBox<>(new String[]{"Rappi", "PedidosYa", "Otro"});
        txtNombre = new JTextField(15); txtDni = new JTextField(15);
        txtTelefono = new JTextField(15); txtDireccion = new JTextField(15);
        lblTiempoEstimado = new JLabel("Tiempo: 0 min");
        lblTiempoEstimado.setFont(new Font("SansSerif", Font.BOLD, 14));

        int f = 0;
        gbc.gridx=0; gbc.gridy=f; panelForm.add(new JLabel("Plataforma:"), gbc);
        gbc.gridx=1; gbc.gridy=f; panelForm.add(cbPlataforma, gbc); f++;
        gbc.gridx=0; gbc.gridy=f; panelForm.add(new JLabel("Cliente:"), gbc);
        gbc.gridx=1; gbc.gridy=f; panelForm.add(txtNombre, gbc); f++;
        gbc.gridx=0; gbc.gridy=f; panelForm.add(new JLabel("DNI:"), gbc);
        gbc.gridx=1; gbc.gridy=f; panelForm.add(txtDni, gbc); f++;
        gbc.gridx=0; gbc.gridy=f; panelForm.add(new JLabel("Teléfono:"), gbc);
        gbc.gridx=1; gbc.gridy=f; panelForm.add(txtTelefono, gbc); f++;
        gbc.gridx=0; gbc.gridy=f; panelForm.add(new JLabel("Dirección:"), gbc);
        gbc.gridx=1; gbc.gridy=f; panelForm.add(txtDireccion, gbc); f++;
        gbc.gridx=0; gbc.gridy=f; gbc.gridwidth=2; panelForm.add(lblTiempoEstimado, gbc);

        // --- PANEL PRODUCTOS ---
        JPanel panelProd = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelProd.setBorder(BorderFactory.createTitledBorder("Productos"));
        cbCategoria = new JComboBox<>(catalogoService.getCategorias().toArray(new Categoria[0]));
        cbProducto = new JComboBox<>();
        txtCantidad = new JTextField("1", 3); txtCantidad.setEnabled(false);
        btnAgregarProducto = new JButton("Agregar");
        
        cbCategoria.addActionListener(e -> cargarProductosPorCategoriaComun());
        btnAgregarProducto.addActionListener(e -> agregarProductoComun());
        cargarProductosPorCategoriaComun();

        panelProd.add(new JLabel("Cat:")); panelProd.add(cbCategoria);
        panelProd.add(new JLabel("Prod:")); panelProd.add(cbProducto);
        panelProd.add(new JLabel("Cant:")); panelProd.add(txtCantidad);
        panelProd.add(btnAgregarProducto);

        JPanel top = new JPanel(new BorderLayout());
        top.add(panelForm, BorderLayout.NORTH); top.add(panelProd, BorderLayout.SOUTH);
        add(top, BorderLayout.NORTH);

        // --- CENTRO: TABLA DETALLE + PENDIENTES ---
        initModeloTabla();
        tablaDetalle = new JTable(modeloTabla);
        JScrollPane scrollDet = new JScrollPane(tablaDetalle);
        scrollDet.setBorder(BorderFactory.createTitledBorder("Detalle Actual"));

        // Panel botones detalle
        JPanel pnlBtnDet = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        btnAgregarDelivery = new JButton("CONFIRMAR DELIVERY");
        btnEliminarProducto = new JButton("Borrar item");
        btnLimpiarComanda = new JButton("Limpiar");
        
        btnAgregarDelivery.addActionListener(e -> agregarDelivery());
        btnEliminarProducto.addActionListener(e -> eliminarProductoSeleccionadoComun());
        btnLimpiarComanda.addActionListener(e -> eliminarComandaComun());
        
        pnlBtnDet.add(btnEliminarProducto); pnlBtnDet.add(btnLimpiarComanda); pnlBtnDet.add(btnAgregarDelivery);

        // Tabla Pendientes
        String[] cols = {"ID", "Cliente", "Plat.", "Total", "Tiempo", "Estado"};
        modeloPendientes = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        tablaPendientes = new JTable(modeloPendientes);
        JScrollPane scrollPend = new JScrollPane(tablaPendientes);
        scrollPend.setBorder(BorderFactory.createTitledBorder("Deliveries en Curso (Pendientes)"));

        JPanel center = new JPanel(new GridLayout(2, 1));
        JPanel p1 = new JPanel(new BorderLayout()); p1.add(scrollDet, BorderLayout.CENTER); p1.add(pnlBtnDet, BorderLayout.SOUTH);
        center.add(p1);
        center.add(scrollPend);
        add(center, BorderLayout.CENTER);

        // --- SOUTH ---
        JPanel south = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        btnEntregado = new JButton("MARCAR ENTREGADO / COBRAR");
        btnVolver = new JButton("Volver");
        
        btnEntregado.addActionListener(e -> marcarEntregado());
        btnVolver.addActionListener(e -> volverAlMenu());
        
        south.add(btnEntregado); south.add(btnVolver);
        add(south, BorderLayout.SOUTH);
    }

    @Override protected void onDetalleActualizado() {
        actualizarTiempoEstimado();
    }

    private void actualizarTiempoEstimado() {
        int b=0, e=0, p=0;
        for(int i=0; i<modeloTabla.getRowCount(); i++){
            String nom = modeloTabla.getValueAt(i,0).toString();
            int cant = Integer.parseInt(modeloTabla.getValueAt(i,1).toString());
            Producto prod = catalogoService.buscarProductoPorNombre(nom);
            if(prod!=null){
                switch(prod.getCategoria().getTipo()){
                    case BEBIDAS -> b+=cant; case ENTRADA -> e+=cant; case POSTRES -> p+=cant;
                }
            }
        }
        lblTiempoEstimado.setText("Tiempo est: " + Delivery.calcularTiempo(b,e,p) + " min");
    }

    private void agregarDelivery() {
        if(modeloTabla.getRowCount()==0) {
            JOptionPane.showMessageDialog(this, "Agregue productos."); return;
        }
        String nom = txtNombre.getText().trim();
        String dir = txtDireccion.getText().trim();
        if(nom.isEmpty() || dir.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nombre y dirección obligatorios."); return;
        }

        // Calcular contadores y TOTAL
        int b=0, e=0, p=0;
        double total = 0.0;

        for(int i=0; i<modeloTabla.getRowCount(); i++){
            String nProd = modeloTabla.getValueAt(i,0).toString();
            int cant = Integer.parseInt(modeloTabla.getValueAt(i,1).toString());
            double sub = Double.parseDouble(modeloTabla.getValueAt(i,3).toString());
            
            total += sub; // Sumamos al total

            Producto prod = catalogoService.buscarProductoPorNombre(nProd);
            if(prod!=null){
                switch(prod.getCategoria().getTipo()){
                    case BEBIDAS -> b+=cant; case ENTRADA -> e+=cant; case POSTRES -> p+=cant;
                }
            }
        }

        Delivery d = new Delivery(cbPlataforma.getSelectedItem().toString(),
                nom, txtDni.getText(), txtTelefono.getText(), dir, b, e, p, total); // Pasamos total

        deliveryService.registrarDelivery(d);
        actualizarTablaPendientes();
        modeloTabla.setRowCount(0);
        txtNombre.setText(""); txtDni.setText(""); txtTelefono.setText(""); txtDireccion.setText("");
        onDetalleActualizado();
    }

    private void actualizarTablaPendientes() {
        modeloPendientes.setRowCount(0);
        for(Delivery d : deliveryService.getPendientes()){
            modeloPendientes.addRow(new Object[]{
                d.getId(), d.getNombreCliente(), d.getPlataforma(),
                String.format("S/ %.2f", d.getTotal()), // Mostramos total
                d.getTiempoEstimado() + " min", "PENDIENTE"
            });
        }
    }

    private void marcarEntregado() {
        int r = tablaPendientes.getSelectedRow();
        if(r == -1) { JOptionPane.showMessageDialog(this, "Seleccione un delivery."); return; }
        
        int id = Integer.parseInt(modeloPendientes.getValueAt(r, 0).toString());
        
        // 1. Pedir método de pago
        TipoPago[] opc = TipoPago.values();
        TipoPago pago = (TipoPago) JOptionPane.showInputDialog(this, 
                "El motorizado reporta pago con:", "Confirmar Entrega", 
                JOptionPane.QUESTION_MESSAGE, null, opc, opc[0]);
        
        if(pago == null) return; // Cancelar

        // 2. Marcar como entregado en servicio delivery
        Delivery d = deliveryService.marcarEntregado(id);
        
        if(d != null) {
            // 3. REGISTRAR EN VENTAS (Para que salga en reporte)
            ventaService.registrarVentaDeDelivery(d, mesero, pago);

            JOptionPane.showMessageDialog(this, "Entregado y registrado en caja con " + pago);
            actualizarTablaPendientes();
        }
    }

    private void volverAlMenu() {
        if(mainFrame!=null) mainFrame.setVisible(true);
        dispose();
    }
}








