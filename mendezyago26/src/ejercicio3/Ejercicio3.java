/*
 * Objetivo: Solicitar datos y comprobar si cumple los requisitos.
 * Autor: Yago Méndez Jiménez
 * Fecha: 7/10/2026
 */

package ejercicio3;

import java.util.Scanner;

public class Ejercicio3 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		int edad;
		System.out.print("Edad: ");
		edad = teclado.nextInt();
		
		teclado.nextLine(); // Soluciona el bug del intro
		
		if (edad >= 18) { // Si edad es 18 o más
			String nombre;
			System.out.print("Nombre: ");
			nombre = teclado.nextLine();
			
			String apellidos;
			System.out.print("Apellidos: ");
			apellidos = teclado.nextLine();
			
			System.out.println("\nNombre: " + nombre + "\nApellidos: " + apellidos + "\n"
					+ "Edad: " + edad + "\n\nUsted ha sido admitido");
		} else {
			System.out.println("No tiene la edad requerida para realizar estos estudios.");
		}
		
		teclado.close();

	}

}
