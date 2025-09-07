package com.pt.punto1.impl;

import com.pt.punto1.interfaces.Pila;

/**
 * Implementación de una Pila usando arreglos.
 * Sigue el principio LIFO (Last-In, First-Out) - último en entrar, primero en salir.
 *
 * @author Pablo Tocalini
 * @version 1.0
 */
public class PilaImpl implements Pila {

    private int [] array;   // Arreglo para almacenar los elementos de la pila
    private int indice;    // Índice que indica la posición del próximo elemento a insertar

    /**
     * Constructor con parámetro de capacidad.
     * @param largo Capacidad inicial de la pila
     */
    public PilaImpl(int largo) {
        this.inicializarPila(largo);
    }

    // Constructor sin argumentos para la inicializacion de la pila
    public PilaImpl() {
        this(100);
    }

    /**
     * Inicializa la pila con una capacidad específica.
     * @param largo Capacidad máxima de la pila
     */
    @Override
    public void inicializarPila(int largo) {
        this.array = new int [largo];
        this.indice = 0;
    }

    /**
     * Agrega un elemento en el tope de la pila.
     * @param x Elemento a apilar
     */
    @Override
    public void apilar(int x) {
        this.array[indice] = x;
        this.indice++;
    }

    /**
     * Elimina el elemento del tope de la pila.
     */
    @Override
    public void desapilar() {
        this.indice--;
    }

    /**
     * Verifica si la pila está vacía.
     * @return <code>true</code> si la pila no contiene elementos, <code>false</code> en caso contrario
     */
    @Override
    public boolean pilaVacia() {
        return this.indice == 0;
    }

    /**
     * Obtiene el elemento del tope de la pila sin eliminarlo.
     * @return El elemento en el tope de la pila
     */
    @Override
    public int tope() {
        return this.array[indice - 1];
    }

}
