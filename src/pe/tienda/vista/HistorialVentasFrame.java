package pe.tienda.vista;

import pe.tienda.app.AppContext;
import pe.tienda.modelo.Usuario;
import pe.tienda.modelo.Venta;
import pe.tienda.servicio.UsuarioService;
import pe.tienda.servicio.VentaService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;

public class HistorialVentasFrame extends JFrame {

    private VentaService ventaService;
    private UsuarioService usuarioService;
    private JTable tabla;
    private DefaultTableModel modelo;
    private JComboBox<Usuario> cbMesero;

    public HistorialVentasFrame(AppContext context) {
        this.ventaService = context.getVentaService();
        this.usuarioService = context.getUsuarioService();
        initComponents();
        cargarMeseros();
        cargarVentas(ventaService.getVentas());
    }

    private void initComponents() {
        setTitle("Historial de ventas / Reportes");
        setSize(900, 500);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel pFiltros = new JPanel(new FlowLayout(FlowLayout.LEFT));
        cbMesero = new JComboBox<>(); cbMesero.setPreferredSize(new Dimension(200,25));
        JButton btnT = new JButton("Todas");
        JButton btnH = new JButton("Hoy");
        JButton btnM = new JButton("Filtrar Mesero");

        btnT.addActionListener(e -> cargarVentas(ventaService.getVentas()));
        btnH.addActionListener(e -> cargarVentas(ventaService.getVentasPorDia(LocalDate.now())));
        btnM.addActionListener(e -> filtrarPorMesero());

        pFiltros.add(new JLabel("Mesero:")); pFiltros.add(cbMesero);
        pFiltros.add(btnT); pFiltros.add(btnH); pFiltros.add(btnM);
        add(pFiltros, BorderLayout.NORTH);

        // Agregamos columna "Pago"
        String[] cols = {"ID", "Hora", "Cliente", "Mesero", "Tipo", "Pago", "Total"};
        modelo = new DefaultTableModel(cols, 0){
            @Override public boolean isCellEditable(int r, int c){return false;}
        };
        tabla = new JTable(modelo);
        add(new JScrollPane(tabla), BorderLayout.CENTER);
    }

    private void cargarVentas(List<Venta> lista) {
        modelo.setRowCount(0);
        for(Venta v : lista){
            modelo.addRow(new Object[]{
                v.getId(),
                v.getFechaHora().toLocalTime().toString().substring(0,5), // solo hora simple
                v.getPedido().getCliente().getNombre(),
                v.getMesero().getNombreCompleto(),
                v.getTipoComprobante(),
                v.getTipoPago(), // Mostramos el pago
                String.format("S/ %.2f", v.getTotal())
            });
        }
    }

    private void cargarMeseros() {
        cbMesero.removeAllItems();
        // Nota: Asegurate que Usuario tenga toString() retornando nombre
        for(Usuario u : usuarioService.getUsuarios()) cbMesero.addItem(u);
    }

    private void filtrarPorMesero() {
        Usuario u = (Usuario) cbMesero.getSelectedItem();
        if(u!=null) cargarVentas(ventaService.getVentasPorMesero(u));
    }
}

