package pe.tienda.vista;

import pe.tienda.modelo.ItemPedido;
import pe.tienda.modelo.Venta;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ComprobanteFrame extends JFrame {

    private Venta venta;

    public ComprobanteFrame(Venta venta) {
        this.venta = venta;
        initComponents();
    }

    private void initComponents() {
        setTitle("Comprobante - Venta #" + venta.getId());
        setSize(550, 430);
        setLocationRelativeTo(null);
        setResizable(false);

        // ===== Datos arriba =====
        JPanel panelInfo = new JPanel(new GridLayout(5, 1, 5, 5));
        panelInfo.setBorder(BorderFactory.createTitledBorder("Datos del comprobante"));

        panelInfo.add(new JLabel("Cliente: " + venta.getPedido().getCliente().getNombre()));
        panelInfo.add(new JLabel("Mesero: " + venta.getMesero().getNombreCompleto()));
        panelInfo.add(new JLabel("Fecha: " + venta.getFechaHora()));
        panelInfo.add(new JLabel("Tipo: " + venta.getTipoComprobante()));
        panelInfo.add(new JLabel(String.format("Total: S/ %.2f", venta.getTotal())));

        // ===== Detalle de items =====
        String[] cols = {"Producto", "Cant.", "Precio", "Subtotal"};
        DefaultTableModel model = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r,int c){return false;}
        };

        for (ItemPedido item : venta.getPedido().getItems()) {
            model.addRow(new Object[]{
                    item.getProducto().getNombre(),
                    item.getCantidad(),
                    item.getProducto().getPrecio(),
                    item.getSubtotal()
            });
        }

        JTable tabla = new JTable(model);

        DefaultTableCellRenderer centro = new DefaultTableCellRenderer();
        centro.setHorizontalAlignment(SwingConstants.CENTER);
        DefaultTableCellRenderer derecha = new DefaultTableCellRenderer();
        derecha.setHorizontalAlignment(SwingConstants.RIGHT);

        tabla.getColumnModel().getColumn(1).setCellRenderer(centro);
        tabla.getColumnModel().getColumn(2).setCellRenderer(derecha);
        tabla.getColumnModel().getColumn(3).setCellRenderer(derecha);

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBorder(BorderFactory.createTitledBorder("Detalle"));

        // ===== Botones =====
        JButton btnImprimir = new JButton("Imprimir / Guardar PDF");
        btnImprimir.addActionListener(e ->
                JOptionPane.showMessageDialog(this,
                        "Aquí iría la lógica real de impresión o generación de PDF.\n" +
                        "Para el proyecto puedes dejarlo así o luego conectar una librería de PDF.",
                        "Imprimir",
                        JOptionPane.INFORMATION_MESSAGE)
        );

        JButton btnCerrar = new JButton("Cerrar");
        btnCerrar.addActionListener(e -> dispose());

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panelBotones.add(btnImprimir);
        panelBotones.add(btnCerrar);

        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(panelInfo, BorderLayout.NORTH);
        getContentPane().add(scroll, BorderLayout.CENTER);
        getContentPane().add(panelBotones, BorderLayout.SOUTH);
    }
}

