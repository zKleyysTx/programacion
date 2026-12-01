/*
 * Objetivo: Solicitar datos relativos al usuario sobre un equipo de fútbol.
 * Autor: Yago Méndez Jiménez
 * Fecha: 30/09/2026
 */

package ejercicio2;

import java.util.Scanner;

public class Ejercicio2 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		String nombreEquipo;
		System.out.print("Nombre del Equipo: ");
		nombreEquipo = teclado.nextLine();
		
		int fundacion;
		System.out.print("Fundado en: ");
		fundacion = teclado.nextInt();
		
		teclado.nextLine(); // Solucionar bug intro
		
		String estadio;
		System.out.print("Estadio: ");
		estadio = teclado.nextLine();
		
		String capitan;
		System.out.print("Capitán: ");
		capitan = teclado.nextLine();

	}

}
