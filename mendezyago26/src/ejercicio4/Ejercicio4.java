/*
 * Objetivo: Premiar a los clientes que gastan 300+ euros en un mes con descuento de 50.
 * Autor: Yago Méndez Jiménez
 * Fecha: 8/10/2026
 */

package ejercicio4;

import java.util.Scanner;

public class Ejercicio4 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		String nombre, apellidos;
		int importeGastado1, importeGastado2, importeGastado3, importeGastado4, total;
		double importeMedio;	
		
		System.out.print("Nombre: ");
		nombre = teclado.nextLine();
		
		System.out.print("Apellidos: ");
		apellidos = teclado.nextLine();
		
		
		
		System.out.print("Importe Gastado1: ");
		importeGastado1 = teclado.nextInt();
		
		System.out.print("Importe Gastado2: ");
		importeGastado2 = teclado.nextInt();
		
		System.out.print("Importe Gastado3: ");
		importeGastado3 = teclado.nextInt();
		
		System.out.print("Importe Gastado4: ");
		importeGastado4 = teclado.nextInt();
		
		total = importeGastado1 + importeGastado2 + importeGastado3 + importeGastado4;
		System.out.println("\nTotal: " + total);
		
		importeMedio = total / (double) 4; // Convertir a double para que salga con decimales
		System.out.println("Importe Medio: " + importeMedio);
		
		if (total >= 300) {
			System.out.println("\nSus compras han alcanzado los 300 euros este mes, ahora tiene un "
					+ "vale de descuento de 50 euros.");
		} else {
			System.out.println("\nLo sentimos pero sus compras no han alcanzado los 300 "
					+ "euros este mes, no dispone de descuento.");
		}
		
		teclado.close();

	}

}
