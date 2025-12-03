package pe.tienda.vista;

import pe.tienda.app.AppContext;
import pe.tienda.modelo.Usuario;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    private AppContext context;
    private Usuario mesero;

    private JLabel lblBienvenida;
    private JButton btnNuevoPedido;
    private JButton btnDelivery;
    private JButton btnPrecuentas;
    private JButton btnHistorial;
    private JButton btnSalir;

    public MainFrame(AppContext context, Usuario mesero) {
        this.context = context;
        this.mesero = mesero;
        initComponents();
    }

    private void initComponents() {
        setTitle("Sistema de Ventas - Principal");
        setSize(400, 320);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        lblBienvenida = new JLabel("Bienvenido, " + mesero.getNombreCompleto(), SwingConstants.CENTER);

        btnNuevoPedido = new JButton("Nuevo Pedido");
        btnDelivery = new JButton("Delivery");
        btnPrecuentas = new JButton("Precuentas por cobrar");
        btnHistorial = new JButton("Historial / Reportes");
        btnSalir = new JButton("Salir");

        btnNuevoPedido.addActionListener(e -> {
            NuevoPedidoFrame nuevo = new NuevoPedidoFrame(context, mesero);
            nuevo.setVisible(true);
        });

        btnDelivery.addActionListener(e -> {
            DeliveryFrame deliveryFrame = new DeliveryFrame(context, mesero, this);
            deliveryFrame.setVisible(true);
            this.setVisible(false);
        });

        btnPrecuentas.addActionListener(e -> {
            PrecuentasFrame prec = new PrecuentasFrame(context);
            prec.setVisible(true);
        });

        btnHistorial.addActionListener(e -> {
            HistorialVentasFrame hist = new HistorialVentasFrame(context);
            hist.setVisible(true);
        });

        btnSalir.addActionListener(e -> dispose());

        setLayout(new BorderLayout());
        add(lblBienvenida, BorderLayout.NORTH);

        JPanel panelCentro = new JPanel();
        panelCentro.setLayout(new GridLayout(5, 1, 10, 10));
        panelCentro.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        panelCentro.add(btnNuevoPedido);
        panelCentro.add(btnDelivery);
        panelCentro.add(btnPrecuentas);
        panelCentro.add(btnHistorial);
        panelCentro.add(btnSalir);

        add(panelCentro, BorderLayout.CENTER);
    }
}




