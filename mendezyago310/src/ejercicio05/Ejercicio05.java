/*
 * Objetivo: Recorrer un array y calcular la media.
 * Autor: Yago Méndez Jiménez
 * Fecha: 17/11/2026
 */

package ejercicio05;

import java.util.Scanner;

public class Ejercicio05 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		int numero[] = new int[20]; // Array de 20
		int suma = 0;
		int cantidad = 0;
		
		for (int i = 0; i < numero.length; i++) { // Recorrer array
			System.out.print("Introduce un número: ");
			numero[i] = teclado.nextInt(); // Rellenar array
			suma += numero[i]; // Los valores del array se acumulan en suma
			cantidad++; // Se incrementa en cada vuelta
		}
		
		// Calcular y mostrar media
		System.out.println("Media: " + suma / cantidad);
		teclado.close();

	}

}
