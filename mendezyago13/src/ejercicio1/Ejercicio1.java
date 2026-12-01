/*
 * Objetivo: Solicitar datos al usuario
 * Autor: Yago Méndez Jiménez
 * Fecha: 28/09/2026
 */

package ejercicio1;

import java.util.Scanner;

public class Ejercicio1 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		String nombre;
		System.out.print("Nombre: ");
		nombre = teclado.nextLine();
		
		String apellidos;
		System.out.print("Apellidos: ");
		apellidos = teclado.nextLine();
		
		byte edad;
		System.out.print("Edad: ");
		edad = teclado.nextByte();
		
		teclado.nextLine(); // Solucionar bug del intro
		
		String direccion;
		System.out.print("Dirección: ");
		direccion = teclado.nextLine();
		
		float altura;
		System.out.print("Altura: ");
		altura = teclado.nextFloat();
		
		int peso;
		System.out.print("Peso: ");
		peso = teclado.nextInt();

	}

}
