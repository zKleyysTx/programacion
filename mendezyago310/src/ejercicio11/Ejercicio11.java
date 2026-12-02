/*
 * Objetivo: Arrays del 1-100 y del 100-1.
 * Autor: Yago Méndez Jiménez
 * Fecha: 19/11/2026
 */

package ejercicio11;

public class Ejercicio11 {

	public static void main(String[] args) {
		int arrayNormal[] = new int[100];
		int arrayInverso[] = new int[100];
		
		for (int i = 0; i < arrayNormal.length; i++) { // Rellenar array
			arrayNormal[i] = i + 1; // +1 para que salga 1-100 y no 0-99
			System.out.println(arrayNormal[i]); // Mostrar
		}
		
		for (int i = 99; i >= 0; i--) { // Rellenar array al revés (100-1)
			arrayInverso[i] = i + 1; // +1 para 100-1 y no 99-0
			System.out.println(arrayInverso[i]);
		}

	}

}
