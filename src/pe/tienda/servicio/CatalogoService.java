package pe.tienda.servicio;

import pe.tienda.modelo.Categoria;
import pe.tienda.modelo.Producto;
import pe.tienda.modelo.TipoCategoria;

import java.util.ArrayList;
import java.util.List;

public class CatalogoService {

    private List<Categoria> categorias;
    private List<Producto> productos;

    public CatalogoService() {
        categorias = new ArrayList<>();
        productos = new ArrayList<>();
        cargarDatosIniciales();
    }

    private void cargarDatosIniciales() {
        // ===== CATEGORÍAS =====
        Categoria bebidas  = new Categoria(1, "Bebidas", TipoCategoria.BEBIDAS);
        Categoria entradas = new Categoria(2, "Entrada", TipoCategoria.ENTRADA);
        Categoria postres  = new Categoria(3, "Postres", TipoCategoria.POSTRES);

        categorias.add(bebidas);
        categorias.add(entradas);
        categorias.add(postres);

        // ===== BEBIDAS =====
        productos.add(new Producto(1, "Chicha", bebidas, 4.00));
        productos.add(new Producto(2, "Limonada", bebidas, 4.00));
        productos.add(new Producto(3, "Agua", bebidas, 2.50));
        productos.add(new Producto(4, "Inkacola", bebidas, 5.00));
        productos.add(new Producto(5, "Cocacola", bebidas, 5.00));
        productos.add(new Producto(6, "Sprite", bebidas, 5.00));
        productos.add(new Producto(7, "Maracuya", bebidas, 4.50));
        productos.add(new Producto(8, "Mango", bebidas, 4.50));
        productos.add(new Producto(9, "Surtido", bebidas, 5.50));
        productos.add(new Producto(10, "Cerveza", bebidas, 6.00));

        // ===== ENTRADAS =====
        productos.add(new Producto(11, "Ceviche", entradas, 18.00));
        productos.add(new Producto(12, "Pure de papa", entradas, 6.00));
        productos.add(new Producto(13, "Lomo Saltado", entradas, 16.00));
        productos.add(new Producto(14, "Papa Rellena", entradas, 8.00));
        productos.add(new Producto(15, "Tallarin Saltado", entradas, 14.00));
        productos.add(new Producto(16, "Juane", entradas, 15.00));
        productos.add(new Producto(17, "Tacacho con Cecina", entradas, 16.00));
        productos.add(new Producto(18, "Aji de Gallina", entradas, 14.00));
        productos.add(new Producto(19, "Pollo a la Brasa", entradas, 17.00));
        productos.add(new Producto(20, "Papa a la Huancaína", entradas, 8.00));

        // ===== POSTRES =====
        productos.add(new Producto(21, "Mazamorra Morada", postres, 6.00));
        productos.add(new Producto(22, "Turron", postres, 7.00));
        productos.add(new Producto(23, "Picarones", postres, 6.00));
        productos.add(new Producto(24, "Suspiro", postres, 7.00));
        productos.add(new Producto(25, "KinKong", postres, 8.00));
        productos.add(new Producto(26, "Queso Helado", postres, 6.00));
        productos.add(new Producto(27, "Arroz con Leche", postres, 5.00));
        productos.add(new Producto(28, "Torta de Lucuma", postres, 7.00));
        productos.add(new Producto(29, "Pancackes", postres, 7.00));
        productos.add(new Producto(30, "Crepas", postres, 7.00));
    }

    public List<Categoria> getCategorias() {
        return categorias;
    }

    public List<Producto> getProductos() {
        return productos;
    }

    public List<Producto> getProductosPorCategoria(Categoria categoria) {
        List<Producto> filtrados = new ArrayList<>();
        for (Producto p : productos) {
            if (p.getCategoria().getId() == categoria.getId()) {
                filtrados.add(p);
            }
        }
        return filtrados;
    }

    public Producto buscarProductoPorNombre(String nombre) {
        for (Producto p : productos) {
            if (p.getNombre().equalsIgnoreCase(nombre)) {
                return p;
            }
        }
        return null;
    }
}


