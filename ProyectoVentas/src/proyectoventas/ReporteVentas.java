
package proyectoventas;


import java.util.ArrayList;

public class ReporteVentas {
    private ArrayList<Factura> facturas = new ArrayList<>();

    public void registrarVenta(Factura f) {
        facturas.add(f);
    }

    public void mostrarReporte() {
        double totalGeneral = 0;
        System.out.println("=== REPORTE DE VENTAS ===");
        for (Factura f : facturas) {
            System.out.println(f);
            totalGeneral += f.calcularTotal();
        }
        System.out.println("TOTAL GENERAL: S/ " + totalGeneral);
    }
}

