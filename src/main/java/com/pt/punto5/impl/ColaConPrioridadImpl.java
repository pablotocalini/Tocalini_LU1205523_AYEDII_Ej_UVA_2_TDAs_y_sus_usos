package com.pt.punto5.impl;

import com.pt.punto5.interfaces.ColaConPrioridad;

/**
 * Implementación de una Cola con Prioridad usando arreglos.
 * Los elementos se almacenan ordenados por prioridad de forma descendente.
 * Elementos con mayor prioridad (valor numérico más alto) están al final del arreglo.
 *
 * @author Pablo Tocalini
 * @version 1.0
 */
public class ColaConPrioridadImpl implements ColaConPrioridad {

    /**
     * Clase interna que representa un elemento de la cola con prioridad.
     * Cada elemento contiene un valor y su prioridad asociada.
     */
    class Elemento {
        int valor;  // Valor almacenado en el elemento
        int prioridad;  // Prioridad del elemento (mayor valor = mayor prioridad)
    }

    private int indice; // Cantidad actual de elementos en la cola
    private Elemento[] elementos; // Arreglo para almacenar los elementos

    /**
     * Constructor con parámetro de capacidad.
     * @param largo Capacidad inicial de la cola
     */
    public ColaConPrioridadImpl(int largo) {
        this.inicializarCola(largo);
    }

    /**
     * Constructor por defecto con capacidad inicial de 100 elementos.
     */
    public ColaConPrioridadImpl() {
        this(100);
    }

    /**
     * Inicializa la cola con una capacidad específica.
     * @param largo Capacidad máxima de la cola
     */
    @Override
    public void inicializarCola(int largo) {
        this.elementos =  new Elemento[largo];
        this.indice = 0;
    }
    /**
     * Agrega un elemento a la cola según su prioridad.
     * Los elementos se ordenan de menor a mayor prioridad (ascendente).
     * Los elementos con mayor prioridad quedan al final del arreglo.
     *
     * @param num Valor a almacenar
     * @param prioridad Prioridad del elemento (mayor valor = mayor prioridad)
     */
    @Override
    public void acolarPrioridad(int num, int prioridad) {
        int j = this.indice;
        //Desplazo a la derecha todos los elementos con igual
        //o mayor prioridad que el que voy a ingresar
        for (; j > 0 && this.elementos[j - 1].prioridad >= prioridad; j--) {
            this.elementos[j] =  this.elementos[j - 1];  //Voy moviendo los elementos
        }
        this.elementos[j] = new Elemento();  //Creo un nuevo objeto de tipo Elemento
        // Asigno los valores
        this.elementos[j].valor = num;
        this.elementos[j].prioridad = prioridad;
        this.indice++;  // Aumento en uno el indice
    }

    /**
     * Elimina el elemento de mayor prioridad de la cola.
     */
    @Override
    public void desacolar() {
        this.elementos[indice - 1] = null; // Paso a null el valor de mayor prioridad
        this.indice--;  //Vuelvo el indice una posicion hacia atras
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
     * Obtiene el valor del elemento de mayor prioridad.
     * @return Valor del elemento con mayor prioridad
     */
    @Override
    public int primero() {
        return this.elementos[indice - 1].valor;
    }

    /**
     * Obtiene la prioridad del elemento de mayor prioridad.
     * @return Prioridad del elemento con mayor prioridad
     */
    @Override
    public int prioridad() {
        return this.elementos[indice - 1].prioridad;
    }
}
