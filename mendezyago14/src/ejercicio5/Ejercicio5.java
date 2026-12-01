/*
 * Objetivo: Solicitar datos al usuario para aplicarles funciones de la clase Math.
 * Autor: Yago Méndez Jiménez
 * Fecha: 04/10/2026
 */

package ejercicio5;

import java.util.Scanner;

public class Ejercicio5 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		double num1, num2;
		
		System.out.print("Introduce num1: ");
		num1 = teclado.nextDouble();
		
		System.out.print("Introduce num2: ");
		num2 = teclado.nextDouble();
		
		System.out.println("\nEl número menor es: " + Math.min(num1, num2));
		System.out.println("num1 elevado a num2 es: " + Math.pow(num1, num2));
		System.out.println("La raíz cuadrada de num1 es: " + Math.sqrt(num1));
		System.out.println("Un valor random de num2 es: " + (Math.random() * num2));
		// El último calcula un valor random entre 0 y 1 y lo multiplica por num2
		
		teclado.close();

	}

}
