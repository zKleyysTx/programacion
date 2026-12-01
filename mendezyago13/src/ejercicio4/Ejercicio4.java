/*
 * Objetivo: Realizar programa con tipos enumerados.
 * Autor: Yago Méndez Jiménez
 * Fecha: 30/09/2026
 */

package ejercicio4;

public class Ejercicio4 {
	public enum Tamaños {PEQUEÑA, MEDIANA, GRANDE, EXTRAGRANDE}

	public static void main(String[] args) {
		Tamaños tamaño1 = Tamaños.PEQUEÑA;
		Tamaños tamaño2 = Tamaños.MEDIANA;
		Tamaños tamaño3 = Tamaños.GRANDE;
		Tamaños tamaño4 = Tamaños.EXTRAGRANDE;
		
		System.out.println(Tamaños.PEQUEÑA + ": Mini Whopper");
		System.out.println(Tamaños.MEDIANA + ": Whopper");
		System.out.println(Tamaños.GRANDE + ": Doble Whopper");
		System.out.println(Tamaños.EXTRAGRANDE + ": Extra Whopper");

	}

}
