package com.pt.punto2YPunto4.interfaces;

/**
 * Interfaz que define el Tipo de Dato Abstracto (TDA) para una Cola.
 * Una cola es una estructura de datos que sigue el principio FIFO
 * (First-In, First-Out) - primero en entrar, primero en salir.
 *
 * Precondición general: la cola debe estar inicializada antes de usar cualquier operación.
 *
 * @author Pablo Tocalini
 * @version 1.0
 */
public interface Cola {

    /**
     * Inicializa la cola con una capacidad específica.
     * Este método debe ser llamado antes de cualquier operación.
     *
     * @param largo La capacidad máxima de elementos que podrá almacenar la cola.
     *              Debe ser un valor positivo mayor que cero.
     */
    void inicializarCola(int largo);

    /**
     * Agrega un elemento al final de la cola.
     *
     * @param x El elemento a agregar a la cola.
     */
    void acolar(int x);

    /**
     * Elimina el primer elemento de la cola (elemento más antiguo).
     *
     */
    void desacolar();

    /**
     * Verifica si la cola está vacía.
     *
     * @return <code>true</code> si la cola no contiene elementos, <code>false</code> en caso contrario.
     */
    boolean colaVacia();

    /**
     * Obtiene el primer elemento de la cola sin eliminarlo.
     *
     * @return El elemento más antiguo de la cola (primero en ser agregado).
     */
    int primero();
}
