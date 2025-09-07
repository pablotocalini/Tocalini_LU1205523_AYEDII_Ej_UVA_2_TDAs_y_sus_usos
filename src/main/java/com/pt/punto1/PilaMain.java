package com.pt.punto1;

import com.pt.punto1.impl.PilaImpl;
import com.pt.punto1.interfaces.Pila;

/**
 * Ejercicio 1: Copiar una pila en otra, dejándola en el mismo orden que la original.
 * Al final tendremos dos pilas: la original y la copia.
 *
 * @author Pablo Tocalini
 * @version 1.0
 */
public class PilaMain {

    /**
     * Copia el contenido de una pila original a una pila copia, preservando
     * tanto el orden original como la pila original intacta.
     *
     * @param original La pila original que se desea copiar
     * @param copia La pila donde se almacenará la copia (debe estar inicializada)
     */
    public static void copiarPila(Pila original, Pila copia) {
        // creacion de un objeto de tipo pila para usar como auxiliar para la copia
        Pila aux = new PilaImpl();

        // Primer bucle que pasa la pila a una copia aux (invertida)
        while (!original.pilaVacia()) {
            aux.apilar(original.tope());
            original.desapilar();
        }

        // Bucle para invertir la pila creada en el paso previo y que quede igual a la de origen
        while (!aux.pilaVacia()) {
            copia.apilar(aux.tope());
            original.apilar(aux.tope());
            aux.desapilar();
        }
    }

    public static void main(String[] args) {
        // creación de dos objetos de tipo Pila
        Pila original = new PilaImpl();
        Pila copia = new PilaImpl();

        // Populación de la pila que se usará como modelo
        original.apilar(1);
        original.apilar(2);
        original.apilar(3);
        original.apilar(4);


        // Llamada al metodo para copiar la pila
        copiarPila(original, copia);

        // Chequeo de similitudes entre las pilas
        System.out.println("Pila Original (valor en el tope): " +  original.tope());
        System.out.println("Pila Copiada: (valor en el tope): " +  copia.tope());

    }

}