/*
 * Objetivo: Hacer entrevistas al usuario con nuevas comprobaciones.
 * Autor: Yago Méndez Jiménez
 * Fecha: 15/10/2026
 */

package ejercicio2;

import java.util.Scanner;

public class Ejercicio2 {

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
		
		if (salarioDeseado < 30000 && edad < 45) { // Si se cumplen ambas condiciones
			System.out.print("Años de experiencia: ");
			añosXp = teclado.nextInt();
			System.out.print("Proyectos trabajados anteriormente: ");
			proyectos = teclado.nextInt();
			if (añosXp >= 2 && proyectos >= 3) {
				System.out.println("Enhorabuena. Ha sido contratado");
				if (añosXp >= 5 || proyectos >= 5) { // Si se cumple al menos una condición
					System.out.println("Su salario anual será de 30.000 euros");
				} else {
					System.out.println("Su salario anual será de 25.000 euros");
				}
			} else {
				System.out.println("Lo sentimos pero no cumple nuestro perfil");
			}
		} else {
			System.out.println("Lo sentimos pero no cumple nuestro perfil");
		}
		
		teclado.close();

	}

}
