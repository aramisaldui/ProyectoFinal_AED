package pe.tienda.servicio;

import pe.tienda.modelo.Delivery;

import java.util.ArrayList;
import java.util.List;

public class DeliveryService {

    // Lista doble para pendientes
    private NodoDoble inicioPendiente;
    private NodoDoble finPendiente;

    // Lista simple para entregados
    private NodoSimple inicioEntregado;

    private int siguienteId = 1;

    // NODO DOBLE
    private static class NodoDoble {
        Delivery data;
        NodoDoble next;
        NodoDoble prev;

        NodoDoble(Delivery d) { this.data = d; }
    }

    // NODO SIMPLE
    private static class NodoSimple {
        Delivery data;
        NodoSimple next;

        NodoSimple(Delivery d) { this.data = d; }
    }

    // Registrar delivery pendiente, insertando ORDENADO por tiempoEstimado
    public Delivery registrarDelivery(Delivery d) {
        d.setId(siguienteId++);
        NodoDoble nuevo = new NodoDoble(d);

        if (inicioPendiente == null) {
            inicioPendiente = finPendiente = nuevo;
            return d;
        }

        NodoDoble actual = inicioPendiente;
        while (actual != null && actual.data.getTiempoEstimado() <= d.getTiempoEstimado()) {
            actual = actual.next;
        }

        if (actual == inicioPendiente) {
            // Inserta al inicio
            nuevo.next = inicioPendiente;
            inicioPendiente.prev = nuevo;
            inicioPendiente = nuevo;
        } else if (actual == null) {
            // Inserta al final
            finPendiente.next = nuevo;
            nuevo.prev = finPendiente;
            finPendiente = nuevo;
        } else {
            // Inserta en el medio
            NodoDoble anterior = actual.prev;
            anterior.next = nuevo;
            nuevo.prev = anterior;
            nuevo.next = actual;
            actual.prev = nuevo;
        }

        return d;
    }

    // Lista de deliveries pendientes (en orden de salida)
    public List<Delivery> getPendientes() {
        List<Delivery> lista = new ArrayList<>();
        NodoDoble actual = inicioPendiente;
        while (actual != null) {
            lista.add(actual.data);
            actual = actual.next;
        }
        return lista;
    }

    // Lista de entregados (historial)
    public List<Delivery> getEntregados() {
        List<Delivery> lista = new ArrayList<>();
        NodoSimple actual = inicioEntregado;
        while (actual != null) {
            lista.add(actual.data);
            actual = actual.next;
        }
        return lista;
    }

    // Marcar delivery como entregado (pasa de lista doble a simple)
    public Delivery marcarEntregado(int id) {
        NodoDoble actual = inicioPendiente;

        while (actual != null && actual.data.getId() != id) {
            actual = actual.next;
        }

        if (actual == null) {
            return null; // no encontrado
        }

        Delivery d = actual.data;

        // Quitar de pendientes (lista doble)
        quitarNodoPendiente(actual);

        // Añadir a entregados (lista simple, al inicio)
        d.setEntregado(true);
        NodoSimple n = new NodoSimple(d);
        n.next = inicioEntregado;
        inicioEntregado = n;

        return d;
    }

    // Eliminar delivery pendiente sin pasarlo a entregados
    public boolean eliminarDelivery(int id) {
        NodoDoble actual = inicioPendiente;

        while (actual != null && actual.data.getId() != id) {
            actual = actual.next;
        }

        if (actual == null) {
            return false;
        }

        quitarNodoPendiente(actual);
        return true;
    }

    // Eliminar todos los pendientes
    public void eliminarTodosPendientes() {
        inicioPendiente = null;
        finPendiente = null;
    }

    // ------------- helpers -------------

    private void quitarNodoPendiente(NodoDoble actual) {
        if (actual == inicioPendiente) {
            inicioPendiente = actual.next;
            if (inicioPendiente != null) {
                inicioPendiente.prev = null;
            } else {
                finPendiente = null;
            }
        } else if (actual == finPendiente) {
            finPendiente = actual.prev;
            if (finPendiente != null) {
                finPendiente.next = null;
            } else {
                inicioPendiente = null;
            }
        } else {
            actual.prev.next = actual.next;
            actual.next.prev = actual.prev;
        }
    }
}


