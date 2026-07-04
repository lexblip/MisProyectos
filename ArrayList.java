import java.util.Iterator;

// Clase ArrayList genérica que implementa la interfaz Lista<E>.
public class ArrayList<E> implements Lista<E> {

    // Tamaño máximo inicial por defecto del arreglo
    private static final int MAX = 5;

    // Indica cuántos elementos tiene actualmente la lista
    private int indice = 0;

    // Arreglo donde se almacenan los datos
    private Object[] datos = null; 

    // Constructor por defecto.
    public ArrayList() {
        this(MAX);
    }

    // Constructor que permite indicar el tamaño inicial del arreglo.
    public ArrayList(int tam) {
        if (tam < 0) {
            throw new IllegalArgumentException("El tamaño no puede ser negativo.");
        }
        datos = new Object[tam];
    }

    // Método privado para ayudar al Garbage Collector con todo el arreglo.
    private void asegurarGC() {
        for (int i = 0; i < datos.length; i++) {
            datos[i] = null;
        }
    }

    // Método privado para duplicar/crecer el espacio cuando el arreglo se llena.
    private void crecerArreglo() {
        // Nuevo arreglo con crecimiento del 50%
        Object[] aux = new Object[datos.length + (datos.length / 2) + 1];
        System.arraycopy(datos, 0, aux, 0, datos.length);
        asegurarGC();
        datos = aux;
    }

    // --- MÉTODOS DE LA INTERFAZ LISTA ---

    @Override
    public void agregarElemento(E e) {
        // Por convención estándar, agregarElemento hace lo mismo que agregarFinal
        agregarFinal(e);
    }

    @Override
    public void agregarFinal(E e) {
        // Si el índice llegó al límite del arreglo, necesitamos más espacio
        if (indice >= datos.length) {
            crecerArreglo();
        }
        datos[indice] = e;
        indice++;
    }

    @Override
    public void agregarInicio(E e) {
        if (indice >= datos.length) {
            crecerArreglo();
        }
        // Desplazar elementos una posición a la derecha para liberar el índice 0
        System.arraycopy(datos, 0, datos, 1, indice);
        datos[0] = e;
        indice++;
    }

    @Override
    public void agregarPosicion(E e, int posicion) {
        if (posicion < 0 || posicion > indice) {
            throw new IndexOutOfBoundsException("Posición fuera de rango: " + posicion);
        }
        if (indice >= datos.length) {
            crecerArreglo();
        }
        // Desplazar los elementos desde la posición requerida hacia la derecha
        System.arraycopy(datos, posicion, datos, posicion + 1, indice - posicion);
        datos[posicion] = e;
        indice++;
    }

    @Override
    public E eliminarElemento() {
        // Por defecto elimina el último elemento
        return eliminarElementoFinal();
    }

    @Override
    public E eliminarElementoInicio() {
        if (esVacia()) {
            throw new IllegalStateException("La lista está vacía.");
        }
        @SuppressWarnings("unchecked")
        E eliminado = (E) datos[0];

        // Desplazar todos los elementos una posición a la izquierda
        System.arraycopy(datos, 1, datos, 0, indice - 1);
        
        indice--;
        datos[indice] = null; // Evitar memory leak (ayuda al GC)
        return eliminado;
    }

    @Override
    public E eliminarElementoFinal() {
        if (esVacia()) {
            throw new IllegalStateException("La lista está vacía.");
        }
        indice--;
        @SuppressWarnings("unchecked")
        E eliminado = (E) datos[indice];
        datos[indice] = null; // Evitar memory leak
        return eliminado;
    }

    @Override
    public E eliminarElementoPosicion(int posicion) {
        if (posicion < 0 || posicion >= indice) {
            throw new IndexOutOfBoundsException("Posición fuera de rango: " + posicion);
        }
        @SuppressWarnings("unchecked")
        E eliminado = (E) datos[posicion];

        // Desplazar los elementos restantes a la izquierda para cubrir el hueco
        int elementosAMover = indice - posicion - 1;
        if (elementosAMover > 0) {
            System.arraycopy(datos, posicion + 1, datos, posicion, elementosAMover);
        }

        indice--;
        datos[indice] = null; // Evitar memory leak
        return eliminado;
    }

    @Override
    public boolean esVacia() {
        return indice == 0;
    }

    @Override
    public int numElementos() {
        return indice;
    }

    @Override
    public void limpiarLista() {
        asegurarGC();
        indice = 0;
    }

    @Override
    @SuppressWarnings("unchecked")
    public E[] convertirArreglo() {
        // Crea un arreglo exactamente del tamaño de los elementos válidos actuales
        E[] nuevoArreglo = (E[]) new Object[indice];
        System.arraycopy(datos, 0, nuevoArreglo, 0, indice);
        return nuevoArreglo;
    }

    @Override
    @SuppressWarnings("unchecked")
    public E consultar(int posicion) {
        if (posicion < 0 || posicion >= indice) {
            throw new IndexOutOfBoundsException("Posición fuera de rango: " + posicion);
        }
        return (E) datos[posicion];
    }

    // --- ITERATOR ---
    @Override
    public Iterator<E> iterator() {
        return new Iterator<E>() {
            int i = 0;

            @Override
            public boolean hasNext() {
                return i < indice;
            }

            @Override
            public E next() {
                if (!hasNext()) {
                    throw new java.util.NoSuchElementException();
                }
                @SuppressWarnings("unchecked")
                E aux = (E) datos[i];
                i++;
                return aux;
            }
        };
    }
}
