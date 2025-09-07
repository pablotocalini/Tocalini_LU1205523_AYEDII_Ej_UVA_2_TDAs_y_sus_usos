package com.pt.punto8;

import com.pt.punto6.interfaces.Conjunto;
import com.pt.punto8.impl.MultipleDictionaryImpl;
import com.pt.punto8.interfaces.MultipleDictionary;

/**
 * Ejercicio 8: Devolver los valores de una clave de un diccionario
 * múltiple dado como entrada.
 *
 * Esta clase principal muestra cómo obtener los valores asociados a una clave
 * específica de un diccionario múltiple.
 *
 * @author Pablo Tocalini
 * @version 1.0
 */

public class MultipleDictionaryMain {

    public static void main(String[] args) {

        // Crear un diccionario múltiple
        MultipleDictionary dictionary = new MultipleDictionaryImpl(3);

        // Agrego valores
        dictionary.add(1,2);
        dictionary.add(1,3);
        dictionary.add(1,4);
        dictionary.add(2,3);
        dictionary.add(3,4);

        // Obtengo todos los valores asociados a la clave 1
        Conjunto keySet = dictionary.getValues(1);

        // Muestro los valores obtenidos
        System.out.println("Los valores de la clave son: " + keySet.toString());
    }
}
