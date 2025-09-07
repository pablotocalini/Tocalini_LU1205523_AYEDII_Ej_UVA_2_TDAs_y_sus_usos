package com.pt.punto5.interfaces;

/**
 * Interfaz que define el Tipo de Dato Abstracto (TDA) para una Cola con Prioridad.
 * Precondición general: la cola debe estar inicializada antes de usar cualquier operación.
 *
 * @author Pablo Tocalini
 * @version 1.0
 */
public interface ColaConPrioridad {

    /**
     * Inicializa la cola con prioridad con una capacidad específica.
     * Este método debe ser llamado antes de cualquier operación.
     *
     * @param largo La capacidad máxima de elementos que podrá almacenar la cola.
     *              Debe ser un valor positivo mayor que cero.
     */
    void inicializarCola(int largo);

    /**
     * Agrega un elemento a la cola según su prioridad.
     *
     * @param num El valor a almacenar en la cola.
     * @param prioridad La prioridad del elemento (mayor valor indica mayor prioridad).
     */
    void acolarPrioridad(int num, int prioridad);

    /**
     * Elimina el elemento de mayor prioridad de la cola.
     */
    void desacolar();

    /**
     * Verifica si la cola está vacía.
     *
     * @return <code>true</code> si la cola no contiene elementos, <code>false</code> en caso contrario.
     */
    boolean colaVacia();

    /**
     * Obtiene el valor del elemento de mayor prioridad sin eliminarlo.
     *
     * @return El valor del elemento con mayor prioridad en la cola.
     */
    int primero();

    /**
     * Obtiene la prioridad del elemento de mayor prioridad sin eliminarlo.
     *
     * @return La prioridad del elemento con mayor prioridad en la cola.
     */
    int prioridad();
}

