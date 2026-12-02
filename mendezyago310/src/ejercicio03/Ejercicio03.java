/*
 * Objetivo: Recorrer un array y averiguar el máximo y el mínimo.
 * Autor: Yago Méndez Jiménez
 * Fecha: 9/11/2026
 */

package ejercicio03;

import java.util.Scanner;

public class Ejercicio03 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		int numero[] = new int[10]; // Array de 10
		int maximo = numero[0]; // Se inicializa con el valor de la posición 0 como máximo
		int minimo = numero[0]; // Igual con el mínimo
		
		for (int i = 0; i < numero.length; i++) { // Recorre el array
			System.out.print("Introduce un número: ");
			numero[i] = teclado.nextInt(); // Rellena el array
			if (i == 0 || numero[i] > maximo) { // Si i es 0 o numero[i] es mayor que maximo
				maximo = numero[i]; // maximo tiene el valor de numero[i]
			}
			if (i == 0 || numero[i] < minimo) { // Igual que con maximo
				minimo = numero[i]; // Igual que con maximo
			}
		}
		
		// Muestra el máximo y el mínimo
		System.out.println("Máximo: " + maximo);
		System.out.println("Mínimo: " + minimo);
		teclado.close();

	}

}
