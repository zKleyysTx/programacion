/*
 * Objetivo: Intercambiar valores solicitados al usuario.
 * Autor: Yago Méndez Jiménez
 * Fecha: 02/10/2026
 */

package ejercicio3;

import java.util.Scanner;

public class Ejercicio3 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		int num1, num2, auxiliar;
		
		System.out.print("Introduce el valor de num1: ");
		num1 = teclado.nextInt();
		
		System.out.print("Introduce el valor de num2: ");
		num2 = teclado.nextInt();
		
		System.out.println("\nValores antes del intercambio: ");
		System.out.println("num1 = " + num1);
		System.out.println("num2 = " + num2);
		
		//Intercambiar valores
		auxiliar = num1; // A auxiliar se le da el valor de num1
		num1 = num2; // A num1 el valor de num2
		num2 = auxiliar; // Y a num2 el valor de auxiliar (que tiene el valor de num1)
		
		System.out.println("\nValores después del intercambio: ");
		System.out.println("num1 = " + num1);
		System.out.println("num2 = " + num2);
		
		teclado.close();

	}

}
