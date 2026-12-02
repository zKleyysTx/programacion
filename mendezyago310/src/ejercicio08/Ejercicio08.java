/*
 * Objetivo: Crear array de 100 números reales randoms entre 0.0 y 1.0 con Math.random() y
 * luego pida un valor real R. Por último mostar cuántos valores del array igual o más que R.
 * Autor: Yago Méndez Jiménez
 * Fecha: 18/11/2026
 */

package ejercicio08;

import java.util.Scanner;

public class Ejercicio08 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		int array[] = new int[100]; // Crea un array de 100
		
		System.out.print("Introduce un valor real: ");
		int r = teclado.nextInt(); // Número a comparar
		
		int igualOMas = 0; // Contador
		
		for (int i = 0; i < array.length; i++) { // Recorrer array
			array[i] = (int) (Math.random()*100); // Rellenar array con 100 números randoms
			if (array[i] >= r) { // Por cada número del array igual o mayor que R, el contador se incrementa
				igualOMas++;
			}
		}
		
		// Mostrar
		System.out.println("Valores del array iguales o superiores a R: " + igualOMas);
		teclado.close();

	}

}
