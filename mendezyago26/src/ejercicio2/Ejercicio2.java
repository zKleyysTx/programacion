/*
 * Objetivo: Solicitar datos y comprobar si cumple los requisitos.
 * Autor: Yago Méndez Jiménez
 * Fecha: 7/10/2026
 */

package ejercicio2;

import java.util.Scanner;

public class Ejercicio2 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		String nombre;
		System.out.print("Nombre: ");
		nombre = teclado.nextLine();
		
		int edad;
		System.out.print("Edad: ");
		edad = teclado.nextInt();
		
		int nota;
		System.out.print("Nota académica: ");
		nota = teclado.nextInt();
		
		if (edad >= 18 && nota >= 7) { // Si ambas condiciones se cumplen
			System.out.println(nombre + ", usted ha sido admitido en el curso, "
					+ "cumple las condiciones requeridas.");
		} else {
			System.out.println(nombre + ", lo sentimos, no ha sido admitido en el "
					+ "curso ya que no cumple los requisitos mínimos.");
		}
		
		teclado.close();
	}

}
