/*
 * Objetivo: Mostrar números del 100 al 1 con do while.
 * Autor: Yago Méndez Jiménez
 * Fecha: 15/10/2026
 */

package ejercicio3;

public class Ejercicio3 {

	public static void main(String[] args) {
		
		int numero = 100;
		
		do {
			System.out.println(numero--); // Se decrementa -1
		} while (numero >= 1); // Hasta que numero sea 1

	}

}
