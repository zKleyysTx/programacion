/*
 * Objetivo: Leer 100 números e indicar si hay algún negativo o no.
 * Autor: Yago Méndez Jiménez
 * Fecha: 20/10/2026
 */

package ejercicio6;

import java.util.Random;

public class Ejercicio6 {

	public static void main(String[] args) {
		Random aleatorio = new Random(); // Suelta números aleatorios.
		
		int numero = aleatorio.nextInt(); // Los números aleatorios serán enteros con el int.
		boolean negativo = false; // Se declara el interruptor en false por defecto.
		
		for (int i = 1; i <= 100; i++) { // El proceso se repetirá 100 veces.
			numero = aleatorio.nextInt();
			System.out.println(numero);
			// numero tendrá un valor random 100 veces (100 números randoms).
		}
		
		if (numero < 0) {
			negativo = true;
		} else {
			negativo = false;
		}
		// Si numero es negativo, negativo será true, si no false.
		
		if (negativo = true) {
			System.out.println("Algún número era negativo.");
			// Si negativo es true, sale este mensaje.
		} else {
			System.out.println("Ningún número era negativo.");
			// Si no es true, sale este.
		}

	}

}
