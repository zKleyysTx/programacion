/*
 * Objetivo: Mostrar números del 1 al 100 con do while.
 * Autor: Yago Méndez Jiménez
 * Fecha: 15/10/2026
 */

package ejercicio2;

public class Ejercicio2 {

	public static void main(String[] args) {
		
		int numero = 1;
		
		do {
			System.out.println(numero++);
		} while (numero <= 100); // Hasta que numero llegue a 100

	}

}
