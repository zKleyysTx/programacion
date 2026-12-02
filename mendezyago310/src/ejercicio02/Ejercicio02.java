/*
 * Objetivo: Pedir 10 números reales, almacenarlos en un array y mostrar la suma de todos
 * sus valores.
 * Autor: Yago Méndez Jiménez
 * Fecha: 9/11/2026
 */

package ejercicio02;

import java.util.Scanner;

public class Ejercicio02 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		int numero[] = new int[10]; // Array de 10 posiciones
		int suma = 0;
		
		for (int i = 0; i < numero.length; i++) { // Recorre el array
			System.out.print("Introduce un número: ");
			numero[i] = teclado.nextInt(); // Introduce un valor en cada posición
			suma += numero[i]; // Suma (acumula) los valores introducidos en la variable suma
		}
		
		System.out.println(suma); // Muestra la suma de todos los valores
		teclado.close();

	}

}
