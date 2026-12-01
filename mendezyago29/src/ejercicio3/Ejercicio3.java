/*
 * Objetivo: Mostrar pares entre 1 al 200.
 * Autor: Yago Méndez Jiménez
 * Fecha: 20/10/2026
 */

package ejercicio3;

public class Ejercicio3 {

	public static void main(String[] args) {
		for (int i = 1; i <= 200; i++) { // Se inicializa en 1, se incrementa hasta 200.
			if (i % 2 == 0)
				System.out.println(i);
			// Sólo muestra los i que entre 2 da resto 0 (pares).
		}

	}

}
