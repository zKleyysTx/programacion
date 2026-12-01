/*
 * Objetivo: Leer secuencia de números hasta un 0 e indicar cuántos son positivos y negativos.
 * Autor: Yago Méndez Jiménez
 * Fecha: 22/10/2026
 */

package ejercicio8;

import java.util.Scanner;

public class Ejercicio8 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		int numero;
		boolean negativo = false;
		int positivos = 0;
		int negativos = 0;
		
		do {
			System.out.print("Escribe un número (0 para terminar): ");
			numero = teclado.nextInt();
			
			if (numero > 0) {
				positivos++;
			} else if (numero < 0) {
				negativo = true;
				negativos++;
			}
		} while (numero != 0); // Se repite mientras no se introduzca un 0.
		
		if (negativo == true) {
			System.out.println("Algún número era negativo.");
		}
		
		System.out.println(positivos + " números son positivos.");
		System.out.println(negativos + " números son negativos.");

	}

}
