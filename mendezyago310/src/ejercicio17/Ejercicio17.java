/*
 * Objetivo: Pedir 20 enteros, los 10 primeros en un array y los 10 últimos en otro.
 * Luego compararlos y decir si son iguales o no.
 * Autor: Yago Méndez Jiménez
 * Fecha: 24/11/2026
 */

package ejercicio17;

import java.util.Arrays;
import java.util.Scanner;

public class Ejercicio17 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		// Crear los arrays
		int array1[] = new int[10];
		int array2[] = new int[10];
		
		for (int i = 0; i <= 19; i++) { // Se repetirá 20 veces
			System.out.print("Valor " + (i + 1) + ": ");
			int valor = teclado.nextInt(); // Introducir valor
			if (i < 10) { // En las 10 primeras vueltas de i
			    array1[i] = valor; // Los valores se guardan en el primer array
			} else { // En las 10 últumas vueltas de i
			    array2[i - 10] = valor; // Se guardan en el segundo array
			    // Se resta 10 para que se empiece a rellenar desde la posición 0 a la 10
			}
		}
		
		Arrays.equals(array1, array2); // Comparar
		
		if (Arrays.equals(array1, array2)) { // Si la comparación es true
		    System.out.println("Los arrays son iguales.");
		} else { // Si es false
		    System.out.println("Los arrays no son iguales.");
		}
		
		teclado.close();

	}

}
