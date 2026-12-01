/*
 * Objetivo: Hacer entrevistas al usuario.
 * Autor: Yago Méndez Jiménez
 * Fecha: 14/10/2026
 */

package ejercicio1;

import java.util.Scanner;

public class Ejercicio1 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		String nombre, apellidos;
		int edad, salarioDeseado, añosXp, proyectos;
		
		System.out.print("Nombre: ");
		nombre = teclado.nextLine();
		
		System.out.print("Apellidos: ");
		apellidos = teclado.nextLine();
		
		System.out.print("Edad: ");
		edad = teclado.nextInt();
		
		System.out.print("Salario deseado: ");
		salarioDeseado = teclado.nextInt();
		
		if (salarioDeseado < 30000 && edad < 45) { // Si se cumplen las dos condiciones
			System.out.print("Años de experiencia: ");
			añosXp = teclado.nextInt();
			System.out.print("Proyectos trabajados anteriormente: ");
			proyectos = teclado.nextInt();
			if (añosXp >= 2 && proyectos >= 3) {
				System.out.println("Enhorabuena. Ha sido contratado");
			} else {
				System.out.println("Lo sentimos pero no cumple nuestro perfil");
			}
		} else {
			System.out.println("Lo sentimos pero no cumple nuestro perfil");
		}
		
		teclado.close();
	}

}
