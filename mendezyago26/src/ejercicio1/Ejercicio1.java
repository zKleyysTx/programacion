/*
 * Objetivo: Solicitar dos números y compararlos
 * Autor: Yago Méndez Jiménez
 * Fecha: 6/10/2026
 */

package ejercicio1;

import java.util.Scanner;

public class Ejercicio1 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		int num1, num2;
		
		System.out.print("Introduce num1: ");
		num1 = teclado.nextInt();
		
		System.out.print("Introduce num2: ");
		num2 = teclado.nextInt();
		
		if (num1 > num2) { // Si num1 es mayor que num2
			System.out.println("num1 es mayor que num2.");
		} else if (num1 < num2) { // Si num1 es menor que num2
			System.out.println("num1 es menor que num2.");
		} else { // Si no se cumple ninguna de las condiciones anteriores
			System.out.println("num1 y num2 son iguales.");
		}
		
		teclado.close();

	}

}
