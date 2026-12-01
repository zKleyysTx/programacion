/*
 * Objetivo: Solicitar datos al usuario para aplicarles las funciones de la clase Math.
 * Autor: Yago Méndez Jiménez
 * Fecha: 04/10/2026
 */

package ejercicio4;

import java.util.Scanner;

public class Ejercicio4 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		double numero;
		
		System.out.print("Introduce un número decimal: ");
		numero = teclado.nextDouble();
		
		System.out.println("\nNúmero introducido: " + numero);
		
		System.out.println("Math.ceil(): " + Math.ceil(numero));
		System.out.println("Math.floor(): " + Math.floor(numero));
		System.out.println("Math.round(): " + Math.round(numero));
		
		System.out.println("\nExplicación:");
		System.out.println("ceil() redondea hacia ariba.");
		System.out.println("floor() redondea hacia abajo.");
		System.out.println("round() redondea al más cercano.");
		
		teclado.close();

	}

}
