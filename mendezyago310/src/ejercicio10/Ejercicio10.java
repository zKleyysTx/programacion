/*
 * Objetivo: Cálculos relacionados con la altura de personas.
 * Autor: Yago Méndez Jiménez
 * Fecha: 19/11/2026
 */

package ejercicio10;

import java.util.Scanner;

public class Ejercicio10 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		System.out.print("¿Qué número N de alturas se van a introducir? ");
		int n = teclado.nextInt(); 
		
		double alturas[] = new double[n]; // Longitud que tendrá el array
		double suma = 0.0;
		
		for (int i = 0; i < alturas.length; i++) { // Recorrer array
			System.out.print("Introduce una altura en metros: ");
			alturas[i] = teclado.nextDouble(); // Rellenar array
			suma += alturas[i]; // Sumar todas las alturas
		}
		
		double maximo = alturas[0];
		double minimo = alturas[0]; // Se les asigna por defecto el valor de la posición 0
		
		for (int i = 0; i < alturas.length; i++) {
			if (alturas[i] > maximo) { // Si alturas[i] es mayor que maximo
				maximo = alturas[i]; // maximo tendra el valor de alturas[i]
			}
			if (alturas[i] < minimo) {
				minimo = alturas[i];
			}
		}
		
		double media = suma / alturas.length; // Calcular media
		int encimaMedia = 0;
		int debajoMedia = 0;
		
		for (int i = 0; i < alturas.length; i++) {
			if (alturas[i] > media) { // Si alturas[i] está por encima de la media
				encimaMedia++; // Se incrementa
			}
			if (alturas[i] < media) {
				debajoMedia++;
			}
		}
		
		// Mostrar
		System.out.println("Altura media: " + media + " m");
		System.out.println("Altura máxima: " + maximo + " m");
		System.out.println("Altura mínima: " + minimo + " m");
		System.out.println("Cuántos miden por encima de la media: " + encimaMedia);
		System.out.println("Cuántos miden por debajo de la media: " + debajoMedia);
		teclado.close();

	}

}
