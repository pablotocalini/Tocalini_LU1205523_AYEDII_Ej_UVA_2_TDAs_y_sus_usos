package com.pt.punto7.impl;

import com.pt.punto6.impl.ConjuntoImpl;
import com.pt.punto6.interfaces.Conjunto;
import com.pt.punto7.interfaces.SimpleDictionary;

/**
 * Implementación de un Diccionario Simple usando arreglos.
 * Permite almacenar pares clave-valor donde cada clave es única.
 *
 * @author Pablo Tocalini
 * @version 1.0
 */

public class SimpleDictionaryImpl implements SimpleDictionary {

    /**
     * Clase interna que representa un elemento del diccionario.
     * Cada elemento contiene un par clave-valor.
     */
    class Element {
        int key;
        int value;
    }

    private int keyCount;   // Cantidad de claves almacenadas en el diccionario
    Element[] elements;

    /**
     * Constructor con parámetro de capacidad.
     * @param lenght Capacidad inicial del diccionario (número máximo de claves)
     */
    public SimpleDictionaryImpl(int lenght) {
        this.initialize(lenght);
    }

    /**
     * Constructor por defecto con capacidad inicial de 100 claves.
     */
    public SimpleDictionaryImpl() {
        this(100);
    }

    /**
     * Metodo para buscar la posicion de la clave en el array
     * @param key: clave a buscar
     * @return: el valor de la posicion de la clave en el array o "-1" si no está
     */
    private int getKeyIndex(int key){
        int index = this.keyCount - 1;

        while (index >= 0 && this.elements[index].key != key) {
            index--;
        }
        return index;
    }

    /**
     * Inicializa el diccionario con una capacidad específica.
     * @param lenght Capacidad del diccionario (número máximo de claves)
     */
    @Override
    public void initialize (int lenght) {
        this.elements =  new Element[lenght];
        this.keyCount = 0;
    }

    /**
     * Agrega o actualiza un par clave-valor en el diccionario.
     * Si la clave ya existe, actualiza su valor.
     * Si la clave no existe, crea una nueva entrada.
     * @param key Clave a agregar o actualizar
     * @param value Valor a asociar con la clave
     */
    @Override
    public void add(int key, int value) {
        // Busco la posicion de la clave en el array si es que existe
        int keyPosition = getKeyIndex(key);

        // Si la clave NO existe
        if (keyPosition == -1) {
            keyPosition = keyCount;
            this.elements[keyPosition] = new Element();
            this.elements[keyPosition].key = key;
            this.elements[keyPosition].value = value;
            keyCount++;
        }  else {
            this.elements[keyPosition].value = value;
        }
    }

    /**
     * Elimina una clave y su valor asociado del diccionario.
     * Si la clave no existe, la operación no tiene efecto.
     * @param key Clave a eliminar
     */
    @Override
    public void remove(int key) {
        // Busco la posicion de la clave en el array si es que existe
        int keyPosition = getKeyIndex(key);

        // Si se encuentra la clave a eliminar, desplazo el ultimo elemento a la posicion
        // donde estaba la clave eliminada y retrocedo el indice del array
        if (keyPosition != -1) {
            this.elements[keyPosition] = this.elements[keyCount - 1];
            this.keyCount--;
        }
    }

    /**
     * Recupera el valor asociado a una clave específica.
     * @param key Clave de la que se obtendrá el valor
     * @return Valor asociado a la clave
     */
    @Override
    public int recoverValue(int key) {
        // Busco la posicion de la clave en el array si es que existe
        int keyPosition = getKeyIndex(key);

        return this.elements[keyPosition].value;
    }

    /**
     * Obtiene todas las claves almacenadas en el diccionario como un Conjunto.
     * @return Conjunto con todas las claves existentes en el diccionario
     */
    @Override
    public Conjunto setOfKeys() {
        // Crea un nuevo conjunto con capacidad para todas las claves
        Conjunto keySet = new ConjuntoImpl(this.keyCount);

        // Recorre todas las claves y las agrega al conjunto
        for (int i = 0; i < this.keyCount; i++) {
            keySet.add(this.elements[i].key);
        }
        return keySet;
    }

    /**
     * Verifica si el diccionario está vacío.
     * @return true si el diccionario no contiene claves, false en caso contrario
     */
    @Override
    public boolean isEmpty() {
        return this.keyCount == 0;
    }
}
