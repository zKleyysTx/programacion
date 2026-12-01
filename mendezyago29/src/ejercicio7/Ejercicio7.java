/*
 * Objetivo: Leer 100 números e indicar cuántos positivos y negativos hay.
 * Autor: Yago Méndez Jiménez
 * Fecha: 22/10/2026
 */

package ejercicio7;

import java.util.Random;

public class Ejercicio7 {

	public static void main(String[] args) {
		Random aleatorio = new Random();
		
		int numero = aleatorio.nextInt(); // Números enteros aleatorios.
		int positivos = 0; // Por defecto hay 0 positivos.
		int negativos = 0; // Lo mismo.
		
		for (int i = 1; i <= 100; i++) { // Se repetirá 100 veces.
			numero = aleatorio.nextInt(); // número random (numero).
			System.out.println(numero);
			
			if (numero > 0) {
				positivos++;
			} else {
				negativos++;
			}
			/*
			 *  Si numero es positivo, positivos se incrementa (+1),
			 *  si es negativo, negativos se incrementa (+1).
			 */
		}
		
		System.out.println(positivos + " números son positivos.");
		System.out.println(negativos + " números son negativos.");
		// Muestra cuántas veces ha sido positivo y cuántas veces negativo numero.

	}

}
