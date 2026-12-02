/*
 * Objetivo: Pedir dos valores enteros P y Q, crear un array que contenga todos los valores
 * desde P hasta Q y mostrarlo.
 * Autor: Yago Méndez Jiménez
 * Fecha: 17/11/2026
 */

package ejercicio07;

import java.util.Scanner;

public class Ejercicio07 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		System.out.print("Introduce un valor entero P: ");
		int p = teclado.nextInt();
		
		System.out.print("Introduce un valor entero Q: ");
		int q = teclado.nextInt();
		
		int longArray = q - p + 1; // Longitud del array (se suma 1 porque empieza en 0)
		int array[] = new int[longArray]; // Se asigna la longitud del array
		
		for (int i = 0; i < array.length; i++) { // Recorrer array
			array[i] = p + i; // Se rellena con el valor de p + el valor de i
			System.out.println(array[i]); // Mostrar
		}
		
		teclado.close();

	}

}
