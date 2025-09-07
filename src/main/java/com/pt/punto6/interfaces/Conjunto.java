package com.pt.punto6.interfaces;

/**
 * Interfaz que define el Tipo de Dato Abstracto (TDA) para un Conjunto.
 * Un conjunto es una colección de elementos únicos sin orden específico.
 *
 * Precondición general: el conjunto debe estar inicializado antes de usar cualquier operación.
 *
 * @author Pablo Tocalini
 * @version 1.0
 */
public interface Conjunto {

    /**
     * Inicializa el conjunto con una capacidad específica.
     * Este método debe ser llamado antes de cualquier operación.
     *
     * @param lenght La capacidad máxima de elementos que podrá almacenar el conjunto.
     *               Debe ser un valor positivo mayor que cero.
     */
    void initialize(int lenght);

    /**
     * Agrega un elemento al conjunto si no existe previamente.
     * Si el elemento ya existe en el conjunto, la operación no tiene efecto.
     *
     * @param x El elemento a agregar al conjunto.
     */
    void add(int x);

    /**
     * Verifica si un elemento pertenece al conjunto.
     *
     * @param x El elemento a verificar.
     * @return <code>true</code> si el elemento existe en el conjunto, <code>false</code> en caso contrario.
     */
    boolean belongs(int x);

    /**
     * Elimina un elemento del conjunto.
     * Si el elemento no existe en el conjunto, la operación no tiene efecto.
     *
     * @param x El elemento a eliminar del conjunto.
     */
    void remove(int x);

    /**
     * Verifica si el conjunto está vacío.
     *
     * @return <code>true</code> si el conjunto está vacío,
     * <code>false</code> en otro caso
     */
    boolean isEmpty();

    /**
     * Selecciona y devuelve un elemento arbitrario del conjunto.
     * El elemento devuelto puede ser cualquiera de los elementos del conjunto.
     *
     * @return Un elemento del conjunto.
     */
    int choose();

    /**
     * Obtiene la cantidad de elementos en el conjunto.
     *
     * @return El número de elementos actualmente en el conjunto.
     */
    int lenght();
}
