package pe.tienda.vista;

import pe.tienda.modelo.Categoria;
import pe.tienda.modelo.Producto;
import pe.tienda.servicio.CatalogoService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

/**
 * Frame base con la lógica común de:
 * - Combo de categorías
 * - Combo de productos
 * - Tabla de detalle (producto, cantidad, precio, subtotal)
 * - Agregar / eliminar / limpiar comanda
 *
 * Las subclases solo tienen que implementar onDetalleActualizado()
 * para decidir qué hacer cuando cambia el detalle (actualizar total, tiempo, etc.).
 */
public abstract class AbstractProductosFrame extends JFrame {

    protected CatalogoService catalogoService;

    protected JComboBox<Categoria> cbCategoria;
    protected JComboBox<Producto> cbProducto;
    protected JTextField txtCantidad;
    protected JTable tablaDetalle;
    protected DefaultTableModel modeloTabla;

    protected AbstractProductosFrame(CatalogoService catalogoService) {
        this.catalogoService = catalogoService;
    }

    /**
     * Inicializa el modelo de la tabla con columnas estándar.
     */
    protected void initModeloTabla() {
        String[] columnas = {"Producto", "Cantidad", "Precio", "Subtotal"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
    }

    /**
     * Carga los productos en cbProducto según la categoría seleccionada.
     * Lógica común para todos los frames.
     */
    protected void cargarProductosPorCategoriaComun() {
        Categoria cat = (Categoria) cbCategoria.getSelectedItem();
        cbProducto.removeAllItems();
        if (cat == null) return;

        for (Producto p : catalogoService.getProductosPorCategoria(cat)) {
            cbProducto.addItem(p);
        }
    }

    /**
     * Agrega el producto seleccionado a la tabla (o incrementa cantidad si ya existe).
     * Luego dispara onDetalleActualizado().
     */
    protected void agregarProductoComun() {
        Producto p = (Producto) cbProducto.getSelectedItem();
        if (p == null) {
            JOptionPane.showMessageDialog(this, "Seleccione un producto.");
            return;
        }

        String nombreProd = p.getNombre();
        double precio = p.getPrecio();

        boolean encontrado = false;
        for (int i = 0; i < modeloTabla.getRowCount(); i++) {
            String nombreFila = modeloTabla.getValueAt(i, 0).toString();
            if (nombreFila.equals(nombreProd)) {
                int cantidadActual = Integer.parseInt(modeloTabla.getValueAt(i, 1).toString());
                cantidadActual++;
                modeloTabla.setValueAt(cantidadActual, i, 1);

                double nuevoSubtotal = cantidadActual * precio;
                modeloTabla.setValueAt(nuevoSubtotal, i, 3);

                encontrado = true;
                break;
            }
        }

        if (!encontrado) {
            modeloTabla.addRow(new Object[]{
                    nombreProd,
                    1,
                    precio,
                    precio
            });
        }

        onDetalleActualizado();
    }

    /**
     * Elimina la fila seleccionada de la tabla.
     */
    protected void eliminarProductoSeleccionadoComun() {
        int fila = tablaDetalle.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this,
                    "Seleccione un producto en la tabla para eliminar.",
                    "Aviso",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        modeloTabla.removeRow(fila);
        onDetalleActualizado();
    }

    /**
     * Vacía toda la comanda.
     */
    protected void eliminarComandaComun() {
        if (modeloTabla.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this,
                    "No hay productos en la comanda.",
                    "Aviso",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        int opcion = JOptionPane.showConfirmDialog(this,
                "¿Seguro que desea eliminar toda la comanda?",
                "Confirmar",
                JOptionPane.YES_NO_OPTION);

        if (opcion == JOptionPane.YES_OPTION) {
            modeloTabla.setRowCount(0);
            onDetalleActualizado();
        }
    }

    /**
     * Hook que las subclases implementan:
     * se llama SIEMPRE que cambian los productos (agregar / eliminar / limpiar).
     */
    protected abstract void onDetalleActualizado();
}
