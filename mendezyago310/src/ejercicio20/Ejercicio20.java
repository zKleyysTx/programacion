/*
 * Objetivo: Array de enteros randoms de 1000 posiciones.
 * Autor: Yago Méndez Jiménez
 * Fecha: 01/12/2026
 */


package ejercicio20;

import java.util.Scanner;

public class Ejercicio20 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		int array[] = new int[1000]; // Crear array de 1000
		
		for(int i = 0; i < array.length; i++) { // Recorrer array
			array[i] = (int) (Math.random()*100); // Rellenar con enteros randoms de 0-99
		}
		
		System.out.print("Introduce un valor N entre 0 y 99: ");
		int n = teclado.nextInt(); // Valor a comparar
		
		int veces = 0; // Nº de veces que se repite el valor en el array
		
		for(int i = 0; i < array.length; i++) { // Recorrer array
			if (n == array[i]) { // Cada vez que n coincida con array[i]
				veces++; // Se incrementa
			}
		}
		
		if(veces > 0) { // Si coincide al menos 1 vez
			System.out.println("N aparece " + veces + " veces.");
		} else { 
			System.out.println("N no existe en el array.");
		}
		
		teclado.close();

	}

}
