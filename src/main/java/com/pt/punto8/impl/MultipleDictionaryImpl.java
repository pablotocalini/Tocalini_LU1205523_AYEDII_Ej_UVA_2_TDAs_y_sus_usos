package com.pt.punto8.impl;

import com.pt.punto6.impl.ConjuntoImpl;
import com.pt.punto6.interfaces.Conjunto;
import com.pt.punto8.interfaces.MultipleDictionary;

/**
 * Implementación de un Diccionario Múltiple usando arreglos.
 * Permite almacenar múltiples valores para una misma clave.
 *
 * @author Pablo Tocalini
 * @version 1.0
 */
public class MultipleDictionaryImpl implements MultipleDictionary {

    /**
     * Clase interna que representa un elemento del diccionario.
     * Cada elemento contiene una clave, múltiples valores asociados y un contador
     * de la cantidad de valores.
     */
    class Element {
        int key;
        int[] value;
        int valuesCount;
    }

    Element[] elements;
    int keyCount;   //Contador de la cantidad de claves en el diccionario

    /**
     * Constructor con parámetro de capacidad.
     * @param lenght Capacidad inicial del diccionario (número máximo de claves)
     */
    public MultipleDictionaryImpl(int lenght) {
        this.initialize(lenght);
    }

    /**
     * Constructor por defecto con capacidad inicial de 10 claves.
     */
    public MultipleDictionaryImpl() {
        this(10);
    }

    /**
     * Inicializa el diccionario con una capacidad específica.
     * @param lenght Capacidad del diccionario (número máximo de claves)
     */
    @Override
    public void initialize (int lenght) {
        this.elements = new Element[lenght];  // Crea el arreglo de elementos
        this.keyCount = 0;                    // Inicializa el contador de claves en 0
    }

    /**
     * Busca el índice de una clave en el arreglo de elementos.
     * @param key Clave a buscar
     * @return índice de la clave si existe, -1 si no se encuentra
     */
    private int getKeyIndex(int key){
        //Posición de la última clave
        int index = this.keyCount - 1;

        // Busca hacia atrás hasta encontrar la clave o llegar al inicio
        while (index >= 0 && this.elements[index].key != key) {
            index--;
        }
        return index;
    }

    /**
     * Busca el índice de un valor en el arreglo de valores de un elemento.
     * @param e Elemento donde buscar el valor
     * @param value Valor a buscar
     * @return índice del valor si existe, -1 si no se encuentra
     */
    private int getValueIndex(Element e, int value){
        //Posición del último valor en el arreglo de valores
        int index = e.valuesCount - 1;

        // Busca hacia atrás hasta encontrar el valor o llegar al inicio
        while (index >= 0 && e.value[index] != value) {
            index--;
        }
        return index;
    }

    /**
     * Agrega un valor a una clave. Si la clave no existe, la crea.
     * Si el valor ya existe para la clave, no realiza ninguna acción.
     * @param key Clave a la que agregar el valor
     * @param value Valor a agregar
     */
    @Override
    public void add(int key, int value) {
        // Busca si la clave ya existe en el diccionario
        int keyPosition = this.getKeyIndex(key);

        // Si la clave NO existe (keyPosition == -1)
        if (keyPosition == -1) {
            // Crea una nueva entrada para la clave al final del arreglo
            keyPosition = this.keyCount;                       // La nueva posición será la actual cantidad de claves
            this.elements[keyPosition] = new Element();       // Crea un nuevo elemento
            this.elements[keyPosition].key = key;             // Asigna la clave
            this.elements[keyPosition].valuesCount = 0;       // Inicializa contador de valores en 0
            this.elements[keyPosition].value = new int[100];  // Crea arreglo para 100 valores
            this.keyCount++;                                  // Incrementa el contador de claves
        }

        // Obtiene la referencia al elemento
        Element e = this.elements[keyPosition];

        // Verifica si el valor ya existe para esta clave
        int valuePosition = this.getValueIndex(e, value);

        // Si el valor NO existe
        if (valuePosition == -1) {
            e.value[e.valuesCount] = value;  // Agrega el valor al final del arreglo
            e.valuesCount++;                 // Incrementa el contador de valores para esa clave
        }
        // Si el valor ya existe, no se realiza ninguna acción (evita duplicados)
    }

    /**
     * Elimina una clave y todos sus valores asociados del diccionario.
     * @param key Clave a eliminar
     */
    @Override
    public void remove(int key) {
        // Busca la posición de la clave
        int keyPosition = this.getKeyIndex(key);

        // Si la clave existe, reemplaza el elemento a eliminar con el último elemento
        if (keyPosition != -1) {
            this.elements[keyPosition] = this.elements[this.keyCount - 1];
            this.keyCount--;
        }
    }

    /**
     * Elimina un valor específico de una clave.
     * Si la clave queda sin valores, la elimina del diccionario.
     * @param key Clave de la que elimina el valor
     * @param value Valor a eliminar
     */
    @Override
    public void removeValue(int key, int value) {
        // Busca la posición de la clave
        int keyPosition = this.getKeyIndex(key);

        // Si la clave existe
        if (keyPosition != -1) {
            Element e = this.elements[keyPosition];     // Obtiene referencia al elemento
            // Busca la posición del valor en el arreglo de valores
            int valuePosition = this.getValueIndex(e, value);

            // Si el valor existe reemplaza el valor a eliminar con el último valor
            if (valuePosition != -1) {
                e.value[valuePosition] = e.value[e.valuesCount - 1];
                e.valuesCount--;

                // Si la clave quedó sin valores, elimina la clave completa
                if (e.valuesCount == 0) {
                    this.remove(key);
                }
            }
        }
    }

    /**
     * Obtiene todos los valores asociados a una clave como un Conjunto.
     * @param key Clave de la que obtener los valores
     * @return Conjunto con los valores de la clave, o conjunto vacío si la clave no existe
     */
    @Override
    public Conjunto getValues(int key) {
        // Crea un nuevo conjunto para almacenar los valores
        Conjunto conjunto = new ConjuntoImpl(100);

        // Busca la posición de la clave
        int keyPosition = this.getKeyIndex(key);

        // Si la clave existe
        if (keyPosition != -1) {
            Element e = this.elements[keyPosition];     // Obtiene referencia al elemento
            // Recorre todos los valores y los agrega al conjunto
            for (int i = 0; i < e.valuesCount; i++) {
                conjunto.add(e.value[i]);
            }
        }
        return conjunto;
    }

    /**
     * Obtiene todas las claves del diccionario como un Conjunto.
     * @return Conjunto con todas las claves almacenadas, o conjunto vacío si la clave no existe
     */
    @Override
    public Conjunto getKeys() {
        // Crea un nuevo conjunto para almacenar los valores
        Conjunto conjunto = new ConjuntoImpl(100);

        // Recorre todas las claves almacenadas y agrega cada clave al conjunto
        for (int i = 0; i < this.keyCount; i++) {
            conjunto.add(this.elements[i].key);
        }
        return conjunto;
    }


}
