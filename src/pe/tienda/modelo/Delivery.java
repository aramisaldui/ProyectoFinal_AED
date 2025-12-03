package pe.tienda.modelo;

import java.time.LocalDateTime;

public class Delivery {

    private int id;
    private String plataforma;   
    private String nombreCliente;
    private String dni;
    private String telefono;
    private String direccion;

    private int cantBebidas;
    private int cantEntradas;
    private int cantPostres;
    
    // NUEVO CAMPO: Total monetario
    private double total; 

    private int tiempoEstimado;  
    private boolean entregado;
    private LocalDateTime fechaHoraRegistro;

    public Delivery(int id, String plataforma, String nombreCliente, String dni, 
                    String telefono, String direccion, int cantBebidas, 
                    int cantEntradas, int cantPostres, double total, 
                    int tiempoEstimado, boolean entregado) {

        this.id = id;
        this.plataforma = plataforma;
        this.nombreCliente = nombreCliente;
        this.dni = dni;
        this.telefono = telefono;
        this.direccion = direccion;
        this.cantBebidas = cantBebidas;
        this.cantEntradas = cantEntradas;
        this.cantPostres = cantPostres;
        this.total = total; // Asignar total
        this.tiempoEstimado = tiempoEstimado;
        this.entregado = entregado;
        this.fechaHoraRegistro = LocalDateTime.now();
    }

    // Constructor auxiliar actualizado con TOTAL
    public Delivery(String plataforma, String nombreCliente, String dni, 
                    String telefono, String direccion, int cantBebidas, 
                    int cantEntradas, int cantPostres, double total) {

        this(0, plataforma, nombreCliente, dni, telefono, direccion,
             cantBebidas, cantEntradas, cantPostres, total,
             calcularTiempo(cantBebidas, cantEntradas, cantPostres),
             false);
    }

    public static int calcularTiempo(int bebidas, int entradas, int postres) {
        return entradas * 7 + bebidas * 3 + postres * 2;
    }

    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getPlataforma() { return plataforma; }
    public String getNombreCliente() { return nombreCliente; }
    public String getDni() { return dni; }
    public String getTelefono() { return telefono; }
    public String getDireccion() { return direccion; }
    public int getCantBebidas() { return cantBebidas; }
    public int getCantEntradas() { return cantEntradas; }
    public int getCantPostres() { return cantPostres; }
    
    public double getTotal() { return total; } // Nuevo getter
    
    public int getTiempoEstimado() { return tiempoEstimado; }
    public boolean isEntregado() { return entregado; }
    public void setEntregado(boolean entregado) { this.entregado = entregado; }
    public LocalDateTime getFechaHoraRegistro() { return fechaHoraRegistro; }
}

