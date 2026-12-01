/*
 * Objetivo: Mostrar pares entre 1 al 200.
 * Autor: Yago Méndez Jiménez
 * Fecha: 20/10/2026
 */

package ejercicio4;

import java.util.Scanner;

public class Ejercicio4 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		System.out.print("Hasta qué número quieres contar: ");
		int n = teclado.nextInt();
		// Lo que escriba el teclado es el número(n) hasta el que se contará.
		
		for (int i = 1; i <= n; i++) {
			System.out.println(i);
			// Inicializa en 1, se incrementa hasta llegar al número que escribió el teclado.
		}
		
		teclado.close();

	}

}
