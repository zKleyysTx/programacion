/*
 * Objetivo: Solicitar notas al usuario.
 * Autor: Yago Méndez Jiménez
 * Fecha: 15/10/2026
 */

package ejercicio4;

import java.util.Scanner;

public class Ejercicio4 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		System.out.print("Nota 1: ");
		double nota1 = teclado.nextDouble();
		
		System.out.print("Nota 2: ");
		double nota2 = teclado.nextDouble();
		
		System.out.print("Nota 3: ");
		double nota3 = teclado.nextDouble();
		
		System.out.print("Nota 4: ");
		double nota4 = teclado.nextDouble();
		
		double notaMedia = (nota1 + nota2 + nota3 + nota4) / 4;
		System.out.println("\nNota media: " + notaMedia);
		
		System.out.println("Nota media redondeada hacia arriba: " + Math.ceil(notaMedia));
		System.out.println("Nota media redondeada hacia abajo: " + Math.floor(notaMedia));
		
		if (notaMedia >= 8) { // Si notaMedia pasa de 8
			System.out.println("\nEnhorabuena! Puedes acceder a estudios superiores.");
		} else {
			System.out.println("\nLo sentimos, la nota media no es suficiente para"
					+ " acceder a estudios superiores.");
		}
		
		teclado.close();

	}

}
