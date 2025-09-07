package com.pt.punto5;

import com.pt.punto5.impl.ColaConPrioridadImpl;
import com.pt.punto5.interfaces.ColaConPrioridad;

import java.util.Arrays;

/**
 * Ejercicio 5: Un método que devuelva qué elementos tiene la
 * misma prioridad en una cola con prioridad dada como entrada.
 *
 * @author Pablo Tocalini
 * @version 1.0
 */
public class ColaCPrioridadMain {

    /**
     * Busca todos los elementos con una prioridad específica en una cola con prioridad.
     *! IMPORTANTE: Este método VACÍA la cola original al desacolar todos los elementos.
     *
     * @param colaConPrioridad La cola con prioridad a buscar
     * @param largoCola La capacidad máxima de la cola (para dimensionar el array)
     * @param prioridad La prioridad específica a buscar
     * @return Array con los elementos que tienen la prioridad especificada
     */
    private static int[] buscarElementosPorPrioridad(ColaConPrioridad colaConPrioridad, int largoCola, int prioridad) {
        int[] elementos = new int[largoCola];   // Array para almacenar los resultados
        int indice = 0; // Índice para el array de resultados

        // Recorre toda la cola desacolando elementos
        while(!colaConPrioridad.colaVacia()){
            // Verifica si el elemento actual tiene la prioridad buscada
            if (colaConPrioridad.prioridad() == prioridad) {
                elementos[indice] = colaConPrioridad.primero();
                indice++;
            }
            colaConPrioridad.desacolar();
        }
        return elementos;
    }

    public static void main(String[] args) {
        // Crear una cola con prioridad con capacidad para 10 elementos
        ColaConPrioridad colaConPrioridad = new ColaConPrioridadImpl(10);
        int prioridad = 3;

        // Lleno la cola
        colaConPrioridad.acolarPrioridad(1, 2);
        colaConPrioridad.acolarPrioridad(2, 1);
        colaConPrioridad.acolarPrioridad(3, 3);
        colaConPrioridad.acolarPrioridad(4, 3);
        colaConPrioridad.acolarPrioridad(5, 5);

        System.out.println(colaConPrioridad.primero());
        System.out.println(colaConPrioridad.prioridad());

        // Buscar elementos con prioridad 3
        int[] elementos = buscarElementosPorPrioridad(colaConPrioridad, 5, prioridad);

        // Mostrar resultados
        System.out.printf("Los elementos de la Cola con prioridad '%d' son: ", prioridad);
        String separador = "";
        for (int i = 0; i < elementos.length; i++) {
            if (elementos[i] != 0) {
                System.out.printf("%s%d", separador, elementos[i]);
                separador = ", ";
            }
        }
    }
}
