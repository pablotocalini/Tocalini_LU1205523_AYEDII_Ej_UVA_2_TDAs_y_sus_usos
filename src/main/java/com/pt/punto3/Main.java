package com.pt.punto3;

import com.pt.punto1.impl.PilaImpl;
import com.pt.punto1.interfaces.Pila;
import com.pt.punto2YPunto4.impl.ColaImpl;
import com.pt.punto2YPunto4.interfaces.Cola;

/**
 * Ejercicio 3: Invertir el contenido de una cola usando una pila como estructura auxiliar.
 *
 * @author Pablo Tocalini
 * @version 1.0
 */
public class Main {

    /**
     * Invierte el orden de los elementos en una cola utilizando una pila como estructura auxiliar.
     * El método utiliza el principio LIFO de las pilas para invertir el orden FIFO de la cola.
     *
     * @param colaOriginal La cola cuyo contenido se desea invertir (será modificada directamente).
     */
    private static void invertirColaConPila(Cola colaOriginal) {
        // Crear una pila auxiliar con la misma capacidad que la cola
        Pila pilaAux = new PilaImpl(10);

        // Paso los valores de la cola a la pila
        while (!colaOriginal.colaVacia()) {
            pilaAux.apilar(colaOriginal.primero());
            colaOriginal.desacolar();
        }

        // Paso contrario vuelvo a pasar los valores a la cola (quedan invertidos)
        while (!pilaAux.pilaVacia()) {
            colaOriginal.acolar(pilaAux.tope());
            pilaAux.desapilar();
        }
    }

    public static void main(String[] args) {
        // Crear una cola con capacidad para 10 elementos
        Cola colaOriginal = new ColaImpl(10);

        // Relleno la cola
        colaOriginal.acolar(1);
        colaOriginal.acolar(2);
        colaOriginal.acolar(3);
        colaOriginal.acolar(4);
        colaOriginal.acolar(5);
        colaOriginal.acolar(6);

        System.out.println("Primer valor de la cola antes de invertirla: " + colaOriginal.primero());

        // Llamada al metodo que invierte la cola usando una pila auxiliar
        invertirColaConPila(colaOriginal);

        System.out.println("Primer valor de la cola luego de invertirla: " + colaOriginal.primero());

    }
}
