/*
 * Objetivo: Secuencia del 1 al 10 hasta introducir 10 diez veces.
 * Autor: Yago Méndez Jiménez
 * Fecha: 24/11/2026
 */

package ejercicio14;

public class Ejercicio14 {

	public static void main(String[] args) {
		int array[] = new int[55]; // Crear array
		int posicion = 0; // Contador para saber en qué posición se guardará el próximo número
		
		for (int i = 1; i <= 10; i++) { // Cada valor i es el número que se va a repetir
			// El bucle j controla cuántas veces se guarda el valor actual de i
			/*
			 * Mientras j < i, j se incrementa. Por cada vuelta de j,
			 * se guarda el mismo valor de i hasta que j supere a i.
			 */
		    for (int j = 0; j < i; j++) {
		        array[posicion] = i; // Se le asigna el valor de i a la posición
		        posicion++; // Pasa a la siguiente posición
		    }
		}
		
		for (int i = 0; i < array.length; i++) { // Recorrer array
			System.out.println(array[i]); // Mostrar valores
		}

	}

}
