/*
 * Objetivo: Sumar los valores positivos y los negativos de un array.
 * Autor: Yago Méndez Jiménez
 * Fecha: 12/11/2026
 */

package ejercicio04;

import java.util.Scanner;

public class Ejercicio04 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		int numero[] = new int[20]; // Array de 20
		int sumaPositivos = 0;
		int sumaNegativos = 0;
		
		for (int i = 0; i < numero.length; i++) { // Recorre el array
			System.out.print("Introduce un número: ");
			numero[i] = teclado.nextInt(); // Rellena el array
			if (numero[i] > 0) { // Si numero[i] es positivo
				sumaPositivos += numero[i]; // numero[i] se acumula en sumaPositivos
			} else if (numero[i] < 0) { // Si numero[i] es negativo
				sumaNegativos += numero[i]; // numero[i] se acumula en sumaNegativos
			}		
		}
		
		// Mostrar resultados
		System.out.println("Suma de todos los positivos: " + sumaPositivos);
		System.out.println("Suma de todos los negativos: " + sumaNegativos);
		teclado.close();

	}

}
