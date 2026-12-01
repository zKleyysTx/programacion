/*
 * Objetivo: Adivinar número entero.
 * Autor: Yago Méndez Jiménez
 * Fecha: 18/10/2026
 */

package ejercicio7;

import java.util.Scanner;
import java.util.Random;

public class Ejercicio7 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		Random aleatorio = new Random(); // Suelta números randoms
		
		int numero = aleatorio.nextInt(51); // Número entero (nextInt) entre 1 y 50
		int intento;
		
		System.out.print("Adivina el número: ");
		intento = teclado.nextInt(); // Introducir un número
		
		while (intento != numero) { // Mientras intento no sea numero
			if (intento > numero) { // Si intento es mayor que numero
				System.out.println("mayor");

			} else { // Si intento es menor
				System.out.println("menor");
			}
		
			System.out.print("Prueba otra vez: ");
			intento = teclado.nextInt();
			
		}
		
		// Si intento es numero
		System.out.println("Felicidades, lo has adivinado!");
		teclado.close();

	}

}
