/*
 * Objetivo: Pedir dos valores enteros N y M, crear un array de tamaño N, escribir M en todas
 * sus posiciones y mostrarlo.
 * Autor: Yago Méndez Jiménez
 * Fecha: 17/11/2026
 */

package ejercicio06;

import java.util.Scanner;

public class Ejercicio06 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		System.out.print("Introduce un valor entero positivo N: ");
		int n = teclado.nextInt();
		
		int array[] = new int[n]; // Array de tamaño N
		
		System.out.print("Introduce un valor entero positivo M: ");
		int m = teclado.nextInt();
		
		for (int i = 0; i < array.length; i++) { // Recorrer el array
			array[i] = m; // Rellenar el array con M
			System.out.println(array[i]); // Mostrar
		}
		
		teclado.close();

	}

}
