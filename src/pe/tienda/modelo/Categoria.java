package pe.tienda.modelo;

public class Categoria {
    private int id;
    private String nombre;
    private TipoCategoria tipo;

    public Categoria(int id, String nombre, TipoCategoria tipo) {
        this.id = id;
        this.nombre = nombre;
        this.tipo = tipo;
    }

    public int getId() { 
        return id; 
    }

    public String getNombre() { 
        return nombre; 
    }

    public TipoCategoria getTipo() {
        return tipo;
    }

    @Override
    public String toString() {
        return nombre;
    }
}

