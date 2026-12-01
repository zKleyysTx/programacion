/*
 * Objetivo: Hacer ficha de notas.
 * Autor: Yago Méndez Jiménez
 * Fecha: 10/10/2026
 */


package ejercicio5;

import java.util.Scanner;

public class Ejercicio5 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		String nombre, apellidos, ciclo, palabra;
		int nota;
		
		System.out.print("Nombre: ");
		nombre = teclado.nextLine();
		
		System.out.print("Apellidos: ");
		apellidos = teclado.nextLine();
		
		System.out.print("Ciclo Formativo: ");
		ciclo = teclado.nextLine();
		
		System.out.print("Nota académica: ");
		nota = teclado.nextInt();
		
		if (nota < 5) { // palabra cambia dependiendo de nota
			palabra = "Insuficiente";
		} else if (nota < 6) {
			palabra = "Aprobado";
		} else if (nota < 7) {
			palabra = "Bien";
		} else if (nota < 9) {
			palabra = "Notable";
		} else if (nota <= 10) {
			palabra = "Sobresaliente";
		} else {
			palabra = "Nota no válida";
		}
		
		System.out.println("\nNombre: " + nombre);
		System.out.println("Apellidos: " + apellidos);
		System.out.println("Ciclo Formativo: " + ciclo);
		System.out.println("Nota: " + nota + " (" + palabra + ")");
		
		teclado.close();

	}

}
