package com.pt.punto6.impl;

import com.pt.punto6.interfaces.Conjunto;

/**
 * Implementación de un Conjunto usando arreglos.
 * Un conjunto es una colección de elementos únicos sin orden específico.
 *
 * @author Pablo Tocalini
 * @version 1.0
 */
public class ConjuntoImpl implements Conjunto {

    private int[] array;    // Arreglo para almacenar los elementos del conjunto
    private int indice;     // Cantidad actual de elementos en el conjunto

    /**
     * Constructor con parámetro de capacidad.
     * @param lenght Capacidad inicial del conjunto
     */
    public ConjuntoImpl(int lenght) {
        this.initialize(lenght);
    }

    // Constructor sin parámetros
    public ConjuntoImpl() {
        this(10);
    }

    /**
     * Inicializa el conjunto con una capacidad específica.
     * @param lenght Capacidad máxima del conjunto
     */
    @Override
    public void initialize(int lenght) {
        this.array = new int[lenght];
        this.indice = 0;
    }

    /**
     * Agrega un elemento al conjunto si no existe previamente.
     * @param x Elemento a agregar al conjunto
     */
    @Override
    public void add(int x) {
        // Verifica si el conjunto está lleno
        if (this.indice >= this.array.length) {
            System.out.println("Conjunto lleno, no se puede agregar más elementos");
            return;
        }
        // Chequeo de que el valor a ingresar ya no esté en el conjunto
        if (!this.belongs(x)) {
            this.array[indice] = x; // Agrega el elemento al final
            this.indice++;          // Incrementa el contador de elementos
        }
    }

    /**
     * Verifica si un elemento pertenece al conjunto.
     * @param x Elemento a verificar
     * @return <code>true</code> si el elemento existe en el conjunto, <code>false</code> en caso contrario
     */
    @Override
    public boolean belongs(int x) {
        int i = 0;
        while (i < this.indice && this.array[i] != x) {
            i++;
        }
        // Si i < indice, significa que encontró el elemento
        return i < this.indice;
    }

    /**
     * Elimina un elemento del conjunto.
     * @param x Elemento a eliminar
     */
    @Override
    public void remove(int x) {
        // Recorre todos los elementos del conjunto
        for (int i = 0; i < this.indice; i++) {
            if (this.array[i] == x) {
                // Se fija si es la ultima posición y solo disminuye el indice y sale (no se si es estrictamente necesario esto,
                // ya que las lineas de abajo lo harían tambien
                if (i == this.indice - 1) {
                    this.indice--;
                    return;
                }
                // Reemplaza el elemento a eliminar con el último elemento
                this.array[i] = this.array[indice - 1];
                this.indice--;
            }
        }
    }

    /**
     * Verifica si el conjunto está vacío.
     * @return <code>true</code> si el conjunto está vacío,
     * <code>false</code> en otro caso
     */
    @Override
    public boolean isEmpty() {
        return this.indice == 0;
    }

    /**
     * Selecciona y devuelve un elemento arbitrario del conjunto.
     * @return Un elemento del conjunto
     */
    @Override
    public int choose() {
        if (this.isEmpty()) {
            System.out.println("El conjunto está vacío, no se puede seleccionar un elemento");
        }
        return this.array[indice - 1];
    }

    /**
     * Obtiene la cantidad de elementos en el conjunto.
     * @return Número de elementos en el conjunto
     */
    @Override
    public int lenght() {
        return this.indice;
    }

    /**
     * Representación en String del conjunto.
     * @return String con los elementos del conjunto en formato {elemento1, elemento2, ...}
     */
    @Override
    public String toString() {
        if (this.isEmpty()) {
            return "Conjunto vacío";
        }

        StringBuilder sb = new StringBuilder();
        sb.append("{");
        for (int i = 0; i < this.indice; i++) {
            sb.append(this.array[i]);
            if (i < this.indice - 1) {
                sb.append(", ");
            }
        }
        sb.append("}");
        return sb.toString();
    }
}
