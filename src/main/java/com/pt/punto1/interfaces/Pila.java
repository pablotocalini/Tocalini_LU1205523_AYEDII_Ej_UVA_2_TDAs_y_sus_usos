package com.pt.punto1.interfaces;

/**
 * Interfaz que define el Tipo de Dato Abstracto (TDA) para una Pila.
 * Una pila es una estructura de datos que sigue el principio LIFO
 * (Last-In, First-Out) - último en entrar, primero en salir.
 *
 * Precondición general: la pila debe estar inicializada antes de usar cualquier operación.
 *
 * @author Pablo Tocalini
 * @version 1.0
 */
public interface Pila {

    /**
     * Inicializa la pila con una capacidad específica.
     * Este método debe ser llamado antes de cualquier operación.
     *
     * @param largo La capacidad máxima de elementos que podrá almacenar la pila.
     *              Debe ser un valor positivo mayor que cero.
     */
    void inicializarPila(int largo);

    /**
     * Agrega un elemento en el tope de la pila.
     *
     * @param x El elemento a apilar.
     */
    void apilar(int x);

    /**
     * Elimina el elemento del tope de la pila.
     */
    void desapilar();

    /**
     * Verifica si la pila está vacía.
     *
     * @return <code>true</code> si la pila no contiene elementos, <code>false</code> en caso contrario.
     */
    boolean pilaVacia();

    /**
     * Obtiene el elemento del tope de la pila sin eliminarlo.
     *
     * @return El elemento en el tope de la pila (último elemento apilado).
     */
    int tope();
}
