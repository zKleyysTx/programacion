/*
 * Objetivo: Transformar pesetas a euros y viceversa.
 * Autor: Yago Méndez Jiménez
 * Fecha: 02/10/2026
 */

package ejercicio2;

import java.util.Scanner;

public class Ejercicio2 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		double euros;
		double pesetas;
		
		System.out.print("Introduce una cantidad de euros: ");
		euros = teclado.nextDouble();
		
		pesetas = euros * 166.386; // 1 euro = 166,386 pesetas
		
		System.out.println(euros + " euros son " + pesetas + " pesetas.");
		
		System.out.print("Introduce una cantidad de pesetas: ");
		pesetas = teclado.nextDouble();
		
		euros = pesetas / 166.386;
		
		System.out.println(pesetas + " pesetas son " + euros + " euros.");
		
		teclado.close();
		
	}

}
