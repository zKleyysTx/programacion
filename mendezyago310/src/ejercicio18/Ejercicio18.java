/*
 * Objetivo: Array de 30 con valores randoms ordenados.
 * Autor: Yago Méndez Jiménez
 * Fecha: 25/11/2026
 */

package ejercicio18;

import java.util.Arrays;

public class Ejercicio18 {

	public static void main(String[] args) {
		int array[] = new int[30]; // Crear array
		
		for (int i = 0; i < array.length; i++) { // Recorrer array
			array[i] = (int) (Math.random()*10); // Rellenar las posiciones con números randoms entre 0 y 9
		}
		
		Arrays.sort(array); // Ordenar array
		
		for (int i = 0; i < array.length; i++) {
			System.out.println(array[i]); // Mostrar array
		}

	}

}
