/*
 * Objetivo: Pedir 10 números y media.
 * Autor: Yago Méndez Jiménez
 * Fecha: 18/10/2026
 */

package ejercicio6;

import java.util.Scanner;

public class Ejercicio6 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		System.out.print("Introduce un número (Negativo para terminar): ");
		double numero = teclado.nextDouble();
		
		while (numero >= 0) { // Mientras numero no sea negativo
			System.out.println("Su cuadrado es: " + (numero * numero));
			
			System.out.print("Introduce otro número (Negativo para terminar): ");
			numero = teclado.nextDouble();
		}
		
		teclado.close();

	}

}
