package com.pt.punto7.interfaces;

import com.pt.punto6.interfaces.Conjunto;

/**
 * Interfaz que define el Tipo de Dato Abstracto (TDA) para un Diccionario Simple.
 * Un Diccionario Simple almacena pares clave-valor donde cada clave es única
 * y está asociada a exactamente un valor.
 *
 * @author Pablo Tocalini
 * @version 1.0
 */
public interface SimpleDictionary {

    /**
     * Inicializa el diccionario con una capacidad específica.
     * Este método debe ser llamado antes de cualquier operación.
     *
     * @param lenght La capacidad máxima de claves que podrá almacenar el diccionario.
     *               Debe ser un valor positivo mayor que cero.
     */
    void initialize (int lenght);

    /**
     * Agrega o actualiza un par clave-valor en el diccionario.
     * Si la clave no existe, crea una nueva entrada con el valor especificado.
     * Si la clave ya existe, actualiza su valor con el nuevo valor proporcionado.
     *
     * @param key La clave a agregar o actualizar. Debe ser un entero único.
     * @param value El valor a asociar con la clave. Puede ser cualquier entero.
     */
    void add(int key, int value);

    /**
     * Elimina una clave y su valor asociado del diccionario.
     * Si la clave no existe, la operación no tiene efecto.
     *
     * @param key La clave a eliminar del diccionario.
     */
    void remove(int key);

    /**
     * Recupera el valor asociado a una clave específica.
     *
     * @param key La clave de la que se obtendrá el valor.
     * @return El valor asociado a la clave especificada.
     */
    int recoverValue(int key);

    /**
     * Obtiene todas las claves almacenadas en el diccionario como un Conjunto.
     * El conjunto devuelvo contiene todas las claves que tienen un valor asociado.
     *
     * @return Un Conjunto con todas las claves existentes en el diccionario.
     *         Si el diccionario está vacío, retorna un conjunto vacío.
     */
    Conjunto setOfKeys();

    /**
     * Verifica si el diccionario está vacío.
     *
     * @return true si el diccionario no contiene ninguna clave-valor,
     *         false si contiene al menos un par clave-valor.
     */
    boolean isEmpty();
}
