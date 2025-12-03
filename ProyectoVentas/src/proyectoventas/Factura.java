/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectoventas;

import java.util.ArrayList;
import java.util.Map;

/**
 *
 * @author Bryan
 */
public class Factura {
    private String idFactura;
    private Cliente cliente;
    private ArrayList<Producto> productos;
    private ArrayList<Integer> cantidades;

    // Constructor
    public Factura(String idFactura, Cliente cliente) {
        this.idFactura = idFactura;
        this.cliente = cliente;
        this.productos = new ArrayList<>();
        this.cantidades = new ArrayList<>();
    }

    // Agregar producto con cantidad
   public void agregarProducto(Producto p, int cantidad) {
    for (int i = 0; i < cantidad; i++) {
        productos.add(p);
    }
}

    // Calcular total
    public double calcularTotal() {
        double total = 0;
        for (int i = 0; i < productos.size(); i++) {
            total += productos.get(i).getPrecio() * cantidades.get(i);
        }
        return total;
    }

    // Mostrar factura
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("\nFactura ID: ").append(idFactura);
        sb.append("\nCliente: ").append(cliente.getNombre()).append(" (DNI: ").append(cliente.getDni()).append(")");
        sb.append("\nProductos:\n");

        for (int i = 0; i < productos.size(); i++) {
            Producto p = productos.get(i);
            int cantidad = cantidades.get(i);
            double subtotal = p.getPrecio() * cantidad;
            sb.append(" - ").append(p.getNombre())
              .append(" x").append(cantidad)
              .append(" = S/ ").append(subtotal).append("\n");
        }

        sb.append("TOTAL: S/ ").append(String.format("%.2f", calcularTotal())).append("\n");
        sb.append("-------------------------------");
        return sb.toString();
    }

   public void mostrarFactura() {
    System.out.println("\n========= FACTURA =========");
    System.out.println("Cliente: " + cliente.getNombre());
    System.out.println("-----------------------------");
    
    double total = 0;
    for (Producto p : productos) {
        System.out.println(p.getNombre() + " - S/ " + p.getPrecio());
        total += p.getPrecio();
    }
    
    System.out.println("-----------------------------");
    System.out.println("Total: S/ " + total);
    System.out.println("=============================\n");
} 
  } 



