import java.util.ArrayList;
import java.util.Collections;

public class ListaDoble<T extends Comparable<T>> {
    private Nodo<T> cabeza;
    private Nodo<T> cola;

    public ListaDoble() {
        cabeza = null;
        cola = null;
    }

    // 🔹 Adicionar elemento en orden ascendente
    public void adicionar(T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);

        if (cabeza == null) { // lista vacía
            cabeza = cola = nuevo;
            return;
        }

        // insertar antes si es menor que la cabeza
        if (dato.compareTo(cabeza.dato) < 0) {
            nuevo.siguiente = cabeza;
            cabeza.anterior = nuevo;
            cabeza = nuevo;
            return;
        }

        // insertar al final si es mayor que la cola
        if (dato.compareTo(cola.dato) >= 0) {
            cola.siguiente = nuevo;
            nuevo.anterior = cola;
            cola = nuevo;
            return;
        }

        // insertar en el medio
        Nodo<T> actual = cabeza;
        while (actual != null && dato.compareTo(actual.dato) >= 0) {
            actual = actual.siguiente;
        }

        nuevo.siguiente = actual;
        nuevo.anterior = actual.anterior;
        actual.anterior.siguiente = nuevo;
        actual.anterior = nuevo;
    }

    // 🔹 Mostrar hacia adelante
    public void mostrarAdelante() {
        Nodo<T> actual = cabeza;
        while (actual != null) {
            System.out.print(actual.dato + " ");
            actual = actual.siguiente;
        }
        System.out.println();
    }

    // 🔹 Mostrar hacia atrás
    public void mostrarAtras() {
        Nodo<T> actual = cola;
        while (actual != null) {
            System.out.print(actual.dato + " ");
            actual = actual.anterior;
        }
        System.out.println();
    }

    // 🔹 Ordenar descendentemente
    public void ordenarDesc() {
        if (cabeza == null) return;

        ArrayList<T> elementos = new ArrayList<>();
        Nodo<T> actual = cabeza;
        while (actual != null) {
            elementos.add(actual.dato);
            actual = actual.siguiente;
        }

        Collections.sort(elementos, Collections.reverseOrder());

        // reconstruir lista
        cabeza = cola = null;
        for (T dato : elementos) {
            Nodo<T> nuevo = new Nodo<>(dato);
            if (cabeza == null) cabeza = cola = nuevo;
            else {
                cola.siguiente = nuevo;
                nuevo.anterior = cola;
                cola = nuevo;
            }
        }
    }

    // 🔹 Verificar si existe un elemento
    public boolean existe(T dato) {
        Nodo<T> actual = cabeza;
        while (actual != null) {
            if (actual.dato.equals(dato))
                return true;
            actual = actual.siguiente;
        }
        return false;
    }

    // 🔹 Eliminar una sola ocurrencia
    public void eliminarUna(T dato) {
        Nodo<T> actual = cabeza;

        while (actual != null) {
            if (actual.dato.equals(dato)) {
                if (actual == cabeza) {
                    cabeza = cabeza.siguiente;
                    if (cabeza != null) cabeza.anterior = null;
                } else if (actual == cola) {
                    cola = cola.anterior;
                    cola.siguiente = null;
                } else {
                    actual.anterior.siguiente = actual.siguiente;
                    actual.siguiente.anterior = actual.anterior;
                }
                System.out.println("Se eliminó una ocurrencia de: " + dato);
                return;
            }
            actual = actual.siguiente;
        }
        System.out.println("No se encontró el elemento " + dato);
    }

    // 🔹 Eliminar todas las ocurrencias
    public void eliminarTodas(T dato) {
        boolean eliminado = false;
        Nodo<T> actual = cabeza;

        while (actual != null) {
            if (actual.dato.equals(dato)) {
                eliminado = true;
                if (actual == cabeza) {
                    cabeza = cabeza.siguiente;
                    if (cabeza != null) cabeza.anterior = null;
                } else if (actual == cola) {
                    cola = cola.anterior;
                    cola.siguiente = null;
                } else {
                    actual.anterior.siguiente = actual.siguiente;
                    actual.siguiente.anterior = actual.anterior;
                }
            }
            actual = actual.siguiente;
        }

        if (eliminado)
            System.out.println("Se eliminaron todas las ocurrencias de: " + dato);
        else
            System.out.println("No se encontró el elemento " + dato);
    }

    // 🔹 Calcular y mostrar moda(s)
    public void mostrarModas() {
        if (cabeza == null) {
            System.out.println("La lista está vacía.");
            return;
        }

        ArrayList<T> elementos = new ArrayList<>();
        Nodo<T> actual = cabeza;
        while (actual != null) {
            elementos.add(actual.dato);
            actual = actual.siguiente;
        }

        int maxFrecuencia = 0;
        ArrayList<T> modas = new ArrayList<>();

        for (T e : elementos) {
            int freq = Collections.frequency(elementos, e);
            if (freq > maxFrecuencia) {
                maxFrecuencia = freq;
                modas.clear();
                modas.add(e);
            } else if (freq == maxFrecuencia && !modas.contains(e)) {
                modas.add(e);
            }
        }

        System.out.println("Moda(s): " + modas + " (frecuencia: " + maxFrecuencia + ")");
    }

    // 🔹 Mostrar gráfico de ocurrencias
    public void mostrarGrafico() {
        if (cabeza == null) {
            System.out.println("La lista está vacía.");
            return;
        }

        ArrayList<T> elementos = new ArrayList<>();
        Nodo<T> actual = cabeza;
        while (actual != null) {
            elementos.add(actual.dato);
            actual = actual.siguiente;
        }

        ArrayList<T> unicos = new ArrayList<>();
        for (T e : elementos) {
            if (!unicos.contains(e)) unicos.add(e);
        }

        System.out.println("\n--- Gráfico de ocurrencias ---");
        for (T e : unicos) {
            int freq = Collections.frequency(elementos, e);
            System.out.print(e + " ");
            for (int i = 0; i < freq; i++) System.out.print("*");
            System.out.println();
        }
    }
}
