/*
 * Objetivo: Ranking de puntuaciones de torneo de ajedrez.
 * Autor: Yago Méndez Jiménez
 * Fecha: 25/11/2026
 */

package ejercicio19;

import java.util.Arrays;
import java.util.Scanner;

public class Ejercicio19 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		int ranking[] = new int[8]; // Crear array de 8
		int top = 1; // Puesto del ranking
		
		for (int i = 0; i < ranking.length; i++) { // Recorrer array
			do {
				System.out.print("Puntuación del jugador " + (i + 1) + " (entre 1000 y 2800): ");
				ranking[i] = teclado.nextInt(); // Introducir valor
				
				// Si ranking[i] no está entre 1000 y 2800
				if (ranking[i] < 1000 || ranking[i] > 2800) { 
		            System.out.println("Error: introduce una puntuación entre 1000 y 2800.");
		        }
			} while (ranking[i] < 1000 || ranking[i] > 2800);
			// Mientras se introduzca una puntuación entre 1000 y 2800
			
		}
		
		Arrays.sort(ranking); // Ordena array ascent
		
		System.out.println("\nRanking:");
		
		for (int i = ranking.length - 1; i >= 0; i--) { // Recorrer array descent
			System.out.println("Top " + top + ": " + ranking[i]); // Mostrar
			top++; // Se incrementa el número de puesto del top
		}
		
		teclado.close();

	}

}
