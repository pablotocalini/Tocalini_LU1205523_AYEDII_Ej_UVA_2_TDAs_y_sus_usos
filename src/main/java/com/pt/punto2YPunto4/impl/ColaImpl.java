package com.pt.punto2YPunto4.impl;

import com.pt.punto2YPunto4.interfaces.Cola;

/**
 * Implementación de una Cola usando arreglos.
 * Sigue el principio FIFO (First-In, First-Out) - primero en entrar, primero en salir.
 *
 * @author Pablo Tocalini
 * @version 1.0
 */
public class ColaImpl implements Cola {
    private int [] array;   // Arreglo para almacenar los elementos de la cola
    private int indice;    // Cantidad actual de elementos en la cola

    /**
     * Constructor con parámetro de capacidad.
     * @param largo Capacidad inicial de la cola
     */
    public ColaImpl(int largo) {
        this.inicializarCola(largo);
    }

    // Constructor sin parámetros
    public ColaImpl() {
        this(100);
    }

    /**
     * Inicializa la cola con una capacidad específica.
     * @param largo Capacidad máxima de la cola
     */
    @Override
    public void inicializarCola(int largo) {
        this.array = new int[largo];
        this.indice = 0;
    }

    /**
     * Agrega un elemento al final de la cola.
     * @param x Entero a agregar a la cola
     */
    @Override
    public void acolar(int x) {
        this.array[indice] = x;
        this.indice++;
    }

    /**
     * Chequea que la Cola no esté vacía y luego mueve todos los valores una
     * posición a la izquierda, quedando el 1° valor ingresado eliminado,
     * respetando la estructura FIFO
     */
    @Override
    public void desacolar() {
        if (this.indice == 0) {
            System.out.println("ERROR, la cola está vacía, no se puede desacolar");
            return;
        }

        // Desplaza todos los elementos una posición a la izquierda
        for (int i = 0; i < this.array.length - 1; i++) {
            this.array[i] = this.array[i + 1];
        }
        this.indice--;
    }

    /**
     * Verifica si la cola está vacía.
     * @return <code>true</code> si la cola no contiene elementos, <code>false</code> en caso contrario
     */
    @Override
    public boolean colaVacia() {
        return this.indice == 0;
    }

    /**
     * Obtiene el primer elemento de la cola sin eliminarlo.
     * @return El primer elemento de la cola o -1 si está vacia
     */
    @Override
    public int primero() {
        if (this.indice == 0) {
            System.out.println("ERROR, no se puede obtener el 1° elemento, porque la cola está vacía");
            return -1;
        }
        return this.array[0];
    }
}
