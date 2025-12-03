package pe.tienda.vista;

import pe.tienda.app.AppContext;
import pe.tienda.modelo.Usuario;
import pe.tienda.servicio.UsuarioService;

import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    private AppContext context;
    private UsuarioService usuarioService;

    private JTextField txtUsuario;
    private JPasswordField txtPassword;
    private JLabel lblMensaje;
    private JButton btnIngresar;
    private JButton btnRegistrarEmpleado;

    public LoginFrame(AppContext context) {
        this.context = context;
        this.usuarioService = context.getUsuarioService();
        initComponents();
    }

    private void initComponents() {
        setTitle("Login - Sistema de Ventas");
        setSize(420, 250);
        setLocationRelativeTo(null); // centrar
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        getContentPane().setLayout(new BorderLayout());

        // ===== Panel central: usuario y contraseña =====
        JPanel panelCentro = new JPanel();
        panelCentro.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblUsuario = new JLabel("Usuario:");
        JLabel lblPassword = new JLabel("Contraseña:");
        txtUsuario = new JTextField();
        txtPassword = new JPasswordField();

        Dimension campoGrande = new Dimension(220, 25);
        txtUsuario.setPreferredSize(campoGrande);
        txtPassword.setPreferredSize(campoGrande);

        lblMensaje = new JLabel(" ");
        lblMensaje.setForeground(Color.RED);

        // Fila 0: Usuario
        gbc.gridx = 0;
        gbc.gridy = 0;
        panelCentro.add(lblUsuario, gbc);

        gbc.gridx = 1;
        gbc.gridy = 0;
        panelCentro.add(txtUsuario, gbc);

        // Fila 1: Password
        gbc.gridx = 0;
        gbc.gridy = 1;
        panelCentro.add(lblPassword, gbc);

        gbc.gridx = 1;
        gbc.gridy = 1;
        panelCentro.add(txtPassword, gbc);

        // Fila 2: Mensaje
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        panelCentro.add(lblMensaje, gbc);

        getContentPane().add(panelCentro, BorderLayout.CENTER);

        // ===== Panel inferior: botones =====
        btnIngresar = new JButton("Ingresar");
        btnRegistrarEmpleado = new JButton("Registrar empleado");

        btnIngresar.addActionListener(e -> realizarLogin());
        btnRegistrarEmpleado.addActionListener(e -> registrarEmpleado());

        JPanel panelBotones = new JPanel(new BorderLayout());
        JPanel panelIzq = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JPanel panelDer = new JPanel(new FlowLayout(FlowLayout.RIGHT));

        panelIzq.add(btnIngresar);
        panelDer.add(btnRegistrarEmpleado);

        panelBotones.add(panelIzq, BorderLayout.WEST);
        panelBotones.add(panelDer, BorderLayout.EAST);

        getContentPane().add(panelBotones, BorderLayout.SOUTH);
    }

    private void realizarLogin() {
        String usuario = txtUsuario.getText().trim();
        String password = new String(txtPassword.getPassword());

        if (usuario.isEmpty() || password.isEmpty()) {
            lblMensaje.setText("Complete usuario y contraseña.");
            return;
        }

        Usuario u = usuarioService.validarLogin(usuario, password);

        if (u == null) {
            lblMensaje.setText("Usuario o contraseña incorrectos.");
        } else {
            lblMensaje.setText(" ");
            MainFrame mainFrame = new MainFrame(context, u);
            mainFrame.setVisible(true);
            this.dispose();
        }
    }

    private void registrarEmpleado() {
        String nombre = JOptionPane.showInputDialog(this, "Nombre completo del empleado:");
        if (nombre == null || nombre.trim().isEmpty()) {
            return;
        }

        String usuario = JOptionPane.showInputDialog(this, "Usuario (login):");
        if (usuario == null || usuario.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Usuario no puede estar vacío.");
            return;
        }

        String password = JOptionPane.showInputDialog(this, "Contraseña:");
        if (password == null || password.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Contraseña no puede estar vacía.");
            return;
        }

        usuarioService.registrarUsuario(usuario.trim(), password.trim(), nombre.trim());

        JOptionPane.showMessageDialog(this,
                "Empleado registrado correctamente.\nUsuario: " + usuario,
                "Registro exitoso",
                JOptionPane.INFORMATION_MESSAGE);
    }
}




