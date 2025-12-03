package pe.tienda.vista;

import pe.tienda.app.AppContext;
import pe.tienda.modelo.Pedido;
import pe.tienda.modelo.TipoComprobante;
import pe.tienda.modelo.TipoPago;
import pe.tienda.modelo.Venta;
import pe.tienda.servicio.PedidoService;
import pe.tienda.servicio.VentaService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class PrecuentasFrame extends JFrame {

    private AppContext context;
    private PedidoService pedidoService;
    private VentaService ventaService;
    private JTable tabla;
    private DefaultTableModel modelo;
    private JButton btnCobrar;
    private JButton btnVolver;

    public PrecuentasFrame(AppContext context) {
        this.context = context;
        this.pedidoService = context.getPedidoService();
        this.ventaService = context.getVentaService();
        initComponents();
        cargarPrecuentas();
    }

    private void initComponents() {
        setTitle("Precuentas pendientes");
        setSize(700, 400);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        String[] columnas = {"ID", "Cliente", "Mesero", "Total", "Estado"};
        modelo = new DefaultTableModel(columnas, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };

        tabla = new JTable(modelo);
        add(new JScrollPane(tabla), BorderLayout.CENTER);

        btnCobrar = new JButton("Ver / Cobrar");
        btnVolver = new JButton("Volver");

        btnCobrar.addActionListener(e -> cobrar());
        btnVolver.addActionListener(e -> dispose());

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panelBotones.add(btnCobrar);
        panelBotones.add(btnVolver);

        add(panelBotones, BorderLayout.SOUTH);
    }

    private void cargarPrecuentas() {
        modelo.setRowCount(0);
        List<Pedido> lista = pedidoService.getPedidosPendientes();
        for (Pedido p : lista) {
            modelo.addRow(new Object[]{
                    p.getId(),
                    p.getCliente().getNombre(),
                    p.getMesero().getNombreCompleto(),
                    String.format("S/ %.2f", p.getTotal()),
                    p.isCerrado() ? "CERRADO" : "PENDIENTE"
            });
        }
    }

    private void cobrar() {
        int fila = tabla.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un pedido.");
            return;
        }

        int id = Integer.parseInt(modelo.getValueAt(fila, 0).toString());
        Pedido pedido = pedidoService.getPedidosPendientes().stream()
                .filter(p -> p.getId() == id).findFirst().orElse(null);

        if (pedido == null) return;

        // 1. Elegir Comprobante
        String[] opcComp = {"Boleta Simple", "Boleta Electrónica"};
        int tipoC = JOptionPane.showOptionDialog(this, "¿Qué tipo de comprobante?", "Cobrar",
                JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, opcComp, opcComp[0]);
        if (tipoC == -1) return;
        TipoComprobante tc = (tipoC == 0) ? TipoComprobante.BOLETA_SIMPLE : TipoComprobante.BOLETA_ELECTRONICA;

        // 2. Elegir Método de Pago (NUEVO)
        TipoPago[] opcPago = TipoPago.values();
        TipoPago tp = (TipoPago) JOptionPane.showInputDialog(this, 
                "Seleccione método de pago:", "Pago", 
                JOptionPane.QUESTION_MESSAGE, null, opcPago, opcPago[0]);
        
        if (tp == null) return; // Cancelado

        emitirComprobante(pedido, tc, tp);
    }

    private void emitirComprobante(Pedido p, TipoComprobante tipo, TipoPago pago) {
        p.cerrar();
        // Pasamos también el método de pago
        Venta v = ventaService.registrarVenta(p, tipo, p.getMesero(), pago);
        
        ComprobanteFrame comp = new ComprobanteFrame(v);
        comp.setVisible(true);
        cargarPrecuentas();
    }
}


