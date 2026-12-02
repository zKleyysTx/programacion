/*
 * Objetivo: Crear array de 100 enteros randoms entre 1 y 10 con (1 + Math.random()), que
 * luego pida un valor N y muestre en qué posiciones aparece N.
 * Autor: Yago Méndez Jiménez
 * Fecha: 18/11/2026
 */

package ejercicio09;

import java.util.Scanner;

public class Ejercicio09 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		int array[] = new int[100]; // Crea un array de 100
		
		System.out.print("Introduce un valor N: ");
		int n = teclado.nextInt(); // Número N a comparar
		
		for (int i = 0; i < array.length; i++) { // Recorrer array
			// Rellenar array con 100 números randoms
			array[i] = (int) (1 + Math.random()*10); // +1 para que el rango sea 1-10 y no 0-9
			if (array[i] == n) { // Si el valor del array es igual que N
				System.out.println(i); // Muestra la posición
			}
		}
		
		teclado.close();

	}

}
