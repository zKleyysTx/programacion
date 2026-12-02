/*
 * Objetivo: Secuencia aritmética.
 * Autor: Yago Méndez Jiménez
 * Fecha: 23/11/2026
 */

package ejercicio13;

import java.util.Scanner;

public class Ejercicio13 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		System.out.print("Nº de valores a crear: ");
		int n = teclado.nextInt();
		
		System.out.print("Valor inicial V: ");
		int v = teclado.nextInt();
		
		System.out.print("Incremento I: ");
		int in = teclado.nextInt();
		
		int array[] = new int[n]; // longitud del array
		array[0] = v; // asignar valor inicial a la primera posición
		
		for (int i = 1; i < array.length; i++) { // Empieza en 1 porque 0 ya tiene el valor v
			array[i] = array[i - 1] + in; // la posición actual = la posición anterior + in
		}
		
		for (int i = 0; i < array.length; i++) { // Recorrer array
			System.out.println(array[i]); // Mostrar
		}
		
		teclado.close();

	}

}
