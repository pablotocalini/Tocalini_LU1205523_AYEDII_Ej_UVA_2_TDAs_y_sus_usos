package com.pt.punto7;

import com.pt.punto7.impl.SimpleDictionaryImpl;
import com.pt.punto7.interfaces.SimpleDictionary;

/**
 * Ejercicio 7: Devolver las claves de un diccionario simple
 * dado como entrada.
 */
public class SimpleDictionaryMain {

    public static void main(String[] args) {

        SimpleDictionary dictionary = new SimpleDictionaryImpl(3);

        dictionary.add(1, 1);
        dictionary.add(2, 2);
        dictionary.add(2, 3);
        dictionary.add(444, 4);


        System.out.println("Las claves del diccionario son: " + dictionary.setOfKeys().toString());
    }
}
