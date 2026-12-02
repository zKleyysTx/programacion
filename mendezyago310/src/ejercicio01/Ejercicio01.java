/*
 * Objetivo: Pedir 10 números reales, almacenarlos en un array y mostrar todos sus valores.
 * Autor: Yago Méndez Jiménez
 * Fecha: 4/11/2026
 */

package ejercicio01;

import java.util.Scanner;

public class Ejercicio01 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		int numero[] = new int[10]; // Hacer array de 10 posiciones (0-9)
		
		// Se repite el número de veces de la longitud del array (10)
		// En otras palabras, recorre el array
		for (int i = 0; i < numero.length; i++) {
			System.out.print("Introduce un número: ");
			numero[i] = teclado.nextInt(); // Rellena las posiciones del array
		}
		
		// Recorre el array y muestra el valor de cada posición (numero[i])
		for (int i = 0; i < numero.length; i++) {
			System.out.println(numero[i]);
		}
		
		teclado.close();

	}

}
