package com.pt.punto6;

import com.pt.punto6.impl.ConjuntoImpl;
import com.pt.punto6.interfaces.Conjunto;

/**
 * Ejercicio 6: Devolver la unión de dos conjuntos dados como entrada.
 * La unión de dos conjuntos contiene todos los elementos de ambos conjuntos,
 * sin duplicados.
 *
 * @author Pablo Tocalini
 * @version 1.0
 */

public class ConjuntoMain {

    /**
     * Calcula la unión de dos conjuntos.
     * !IMPORTANTE: Este método MODIFICA los conjuntos originales al vaciarlos.
     *
     * @param set1 Primer conjunto para la unión
     * @param set2 Segundo conjunto para la unión
     * @return Nuevo conjunto que contiene la unión de set1 y set2
     */
    private static Conjunto joinSets(Conjunto set1, Conjunto set2) {
        // Calculo la capacidad máxima para el conjunto resultante
        int setLenght = set1.lenght() + set2.lenght();
        Conjunto set3 = new ConjuntoImpl(setLenght);

        // Agrego todos los elementos del primer conjunto al conjunto resultante
        while (!set1.isEmpty()) {
            int num = set1.choose();    // Selecciona un elemento arbitrario
            set3.add(num);           // Agrega al conjunto resultante (evita duplicados automáticamente)
            set1.remove(num);        // Elimina el elemento del conjunto original
        }

        // Agrega todos los elementos del segundo conjunto al conjunto resultante
        while (!set2.isEmpty()) {
            int num = set2.choose();
            set3.add(num);
            set2.remove(num);
        }
        return set3;
    }

    public static void main(String[] args) {
        // Creo dos conjuntos con capacidad para 5 elementos cada uno
        Conjunto set1 = new ConjuntoImpl(5);
        Conjunto set2 = new ConjuntoImpl(5);

        //Llenamos el conjunto 1
        set1.add(1);
        set1.add(2);
        set1.add(3);
        set1.add(4);
        set1.add(5);

        //Llenamos el conjunto 2
        set2.add(1);
        set2.add(2);
        set2.add(6);
        set2.add(7);
        set2.add(8);

        // Calculo la unión de los dos conjuntos
        Conjunto joinSets = joinSets(set1, set2);

        System.out.println(joinSets);

        //
    }
}
