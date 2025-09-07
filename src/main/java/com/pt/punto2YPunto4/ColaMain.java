package com.pt.punto2YPunto4;


import com.pt.punto2YPunto4.impl.ColaImpl;
import com.pt.punto2YPunto4.interfaces.Cola;

/**
 * Ejercicio 2 y 4: Demostración de operaciones con colas incluyendo
 * - Inversión de una cola usando recursión (sin estructuras auxiliares)
 * - Verificación si una cola es capicúa
 *
 * @author Pablo Tocalini
 * @version 1.0
 */
public class ColaMain {

    /**
     * Crea una copia exacta de la cola original preservando el original.
     *
     * @param colaOriginal La cola que se desea copiar
     * @return Una nueva cola con los mismos elementos en el mismo orden
     */
    private static Cola copiarCola(Cola colaOriginal){
        Cola colaAux = new ColaImpl(10);
        Cola copiaCola = new ColaImpl(10);

        // Primera pasada: copiar elementos a cola auxiliar y a la copia
        while (!colaOriginal.colaVacia()) {
            colaAux.acolar(colaOriginal.primero());
            copiaCola.acolar(colaOriginal.primero());
            colaOriginal.desacolar();
        }

        // Segunda pasada: restaurar la cola original desde la auxiliar
        while(!colaAux.colaVacia()){
            colaOriginal.acolar(colaAux.primero());
            colaAux.desacolar();
        }

        return copiaCola;
    }

    /**
     * Invierte el orden de los elementos en una cola usando recursión.
     *
     * @param copiaCola La cola que se desea invertir (será modificada)
     */
    private static void invertirColaConRecursion(Cola copiaCola) {
        // cola vacía
        if (copiaCola.colaVacia()) {
            return;
        }
        // Paso recursivo:
        // 1. Remover el primer elemento
        int elemento = copiaCola.primero();
        copiaCola.desacolar();

        // 2. Invertir recursivamente el resto de la cola
        invertirColaConRecursion(copiaCola);

        // 3. Agregar el elemento al final (después de la inversión)
        copiaCola.acolar(elemento);
    }

    /**
     * Verifica si una cola es capicúa (se lee igual de izquierda a derecha
     * que de derecha a izquierda) comparándola con su versión invertida.
     *
     * @param colaOriginal Cola original a verificar
     * @param colaInvertida Cola invertida para comparación
     * @return <code>true</code> si la cola es capicúa, <code>false</code> en caso contrario
     */
    private static boolean esCapicua(Cola colaOriginal, Cola colaInvertida) {
        Cola colaAux = new ColaImpl(10);
        boolean esCapicua = true;  //Variable bandera

        // Bucle para chequear elemento a elemento si son iguales
        while (!colaOriginal.colaVacia()) {

            if (colaOriginal.primero() != colaInvertida.primero()) {
                esCapicua = false;
            }
            colaAux.acolar(colaOriginal.primero());
            colaOriginal.desacolar();
            colaInvertida.desacolar();
        }

        // Regenero la cola original
        while (!colaAux.colaVacia()) {
            colaOriginal.acolar(colaAux.primero());
            colaAux.desacolar();
        }

        return esCapicua;
    }


    public static void main(String[] args) {
        Cola colaOriginal = new ColaImpl(10);

        // Relleno la cola ( cola no capicúa)
        colaOriginal.acolar(1);
        colaOriginal.acolar(2);
        colaOriginal.acolar(3);
        colaOriginal.acolar(3);
        colaOriginal.acolar(2);
        colaOriginal.acolar(4);

        // Llamada al metodo que copia la cola original
        Cola copiaCola = copiarCola(colaOriginal);

        // Llamada al metodo que invierte una cola usando recursion
        invertirColaConRecursion(copiaCola);

        // Muestra los resultados de la comparacion entre ambas colas
        if (esCapicua(colaOriginal, copiaCola)) {
            System.out.println("Las colas son capicúa");
        } else {
            System.out.println("Las colas no con capicúa");
        }

    }
}