/*
 * Objetivo: Secuencia del 1 al 10 hasta introducir 10 diez veces con Arrays.fill().
 * Autor: Yago Méndez Jiménez
 * Fecha: 24/11/2026
 */

package ejercicio16;

import java.util.Arrays;

public class Ejercicio16 {

	public static void main(String[] args) {
		int array[] = new int[55]; // Crear array de 55 enteros
		int fromIndex = 0; // Indica donde empezará el siguiente tramo a rellenar
		
		// fromIndex = desde
		// toIndex = hasta
		
		// Se repite 10 veces. i es el número que se escribirá en el array en cada vuelta
        for (int i = 1; i <= 10; i++) {
            int toIndex = fromIndex + i; // El tramo actual termina en from + el valor de i
            // i debe aparecer i veces, por eso se suman i posiciones a fromIndex
            
            // Rellena con i las posiciones desde from hasta to. from se incluye y to se excluye
            // to se excluye porque la cantidad de posiciones rellenadas debe ser to - from
            Arrays.fill(array, fromIndex, toIndex, i);
            
            // Actualiza fromIndex para que el siguiente tramo empiece después del actual
            fromIndex = toIndex;
        }
        
        System.out.println("Secuencia generada:");
        System.out.println(Arrays.toString(array)); // Muestra la cadena con corchetes y comas

	}

}
