/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyectoventas;
import java.util.Scanner;

public class ProyectoVentas {
    static Scanner sc = new Scanner(System.in);
    static Inventario inventario = new Inventario();
    static ListaClientes listaClientes = new ListaClientes();

    public static void main(String[] args) {
        int opcion;
        do {
            System.out.println("\n===== SISTEMA DE VENTAS =====");
            System.out.println("1. Registrar producto");
            System.out.println("2. Mostrar inventario");
            System.out.println("3. Registrar cliente");
            System.out.println("4. Mostrar clientes");
            System.out.println("5. Realizar venta");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt(); sc.nextLine();

            switch (opcion) {
                case 1 -> registrarProducto();
                case 2 -> inventario.mostrarProductos();
                case 3 -> registrarCliente();
                case 4 -> listaClientes.mostrarClientes();
                case 5 -> realizarVenta();
                case 0 -> System.out.println("Saliendo del sistema...");
                default -> System.out.println("Opción no válida.");
            }
        } while (opcion != 0);
    }

    // -------------------- REGISTRO DE PRODUCTO --------------------
    public static void registrarProducto() {
        System.out.print("Código: ");
        String codigo = sc.nextLine();
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Precio: ");
        double precio = sc.nextDouble();
        System.out.print("Stock: ");
        int stock = sc.nextInt(); sc.nextLine();

        inventario.agregarProducto(new Producto(codigo, nombre, precio, stock));
        System.out.println("Producto agregado con éxito.");
    }

    // -------------------- REGISTRO DE CLIENTE --------------------
    public static void registrarCliente() {
        System.out.print("Nombre del cliente: ");
        String nombre = sc.nextLine();
        System.out.print("DNI: ");
        String dni = sc.nextLine();

        listaClientes.agregarCliente(new Cliente(nombre, dni));
        System.out.println("Cliente registrado correctamente.");
    }

    // -------------------- PROCESO DE VENTA --------------------
    public static void realizarVenta() {
        System.out.print("Ingrese DNI del cliente: ");
        String dni = sc.nextLine();

        Cliente cliente = listaClientes.buscarClientePorDni(dni);
        if (cliente == null) {
            System.out.print("Cliente no encontrado. ¿Desea registrarlo? (S/N): ");
            String resp = sc.nextLine();
            if (resp.equalsIgnoreCase("S")) {
                System.out.print("Ingrese nombre: ");
                String nombre = sc.nextLine();
                cliente = new Cliente(nombre, dni);
                listaClientes.agregarCliente(cliente);
                System.out.println("Cliente registrado exitosamente.");
            } else {
                System.out.println("Venta cancelada.");
                return;
            }
        }

        System.out.print("Ingrese ID de la factura: ");
String idFactura = sc.nextLine();
Factura factura = new Factura(idFactura, cliente);

        String continuar;
        do {
            inventario.mostrarProductos();
            System.out.print("Ingrese código del producto: ");
            String codigo = sc.nextLine();
            Producto p = inventario.buscarProductoPorCodigo(codigo);

            if (p == null) {
                System.out.println("Producto no encontrado.");
            } else {
                System.out.print("Cantidad a comprar: ");
                int cantidad = sc.nextInt(); sc.nextLine();
                factura.agregarProducto(p, cantidad);
            }

            System.out.print("¿Agregar otro producto? (S/N): ");
            continuar = sc.nextLine();
        } while (continuar.equalsIgnoreCase("S"));

        factura.mostrarFactura();
        System.out.println("Venta realizada con éxito.");

    }
}

