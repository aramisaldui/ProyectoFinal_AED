package pe.tienda.app;

import pe.tienda.vista.LoginFrame;

import javax.swing.SwingUtilities;

public class Principal {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            AppContext context = new AppContext();
            LoginFrame login = new LoginFrame(context);
            login.setVisible(true);
        });
    }
}


