/*
 * Objetivo: Pedir dos valores enteros N y M, crear un array de tamaño N, escribir M en todas
 * sus posiciones y mostrarlo.
 * Autor: Yago Méndez Jiménez
 * Fecha: 24/11/2026
 */

package ejercicio15;

import java.util.Arrays;
import java.util.Scanner;

public class Ejercicio15 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		System.out.print("Introduce un valor entero N: ");
		int n = teclado.nextInt();
		
		int array[] = new int[n]; // Array de tamaño N
		
		System.out.print("Introduce un valor entero M: ");
		int m = teclado.nextInt();
		
		Arrays.fill(array, m); // .fill mete m en todas las posiciones del array
		
		for (int i = 0; i < array.length; i++) { // Recorrer array
			System.out.println(array[i]); // Mostrar
		}
		
		teclado.close();

	}

}
