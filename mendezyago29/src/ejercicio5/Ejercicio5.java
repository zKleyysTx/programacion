/*
 * Objetivo: Visualizar factorial.
 * Autor: Yago Méndez Jiménez
 * Fecha: 20/10/2026
 */

package ejercicio5;

import java.util.Scanner;
import java.math.BigInteger;

public class Ejercicio5 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		BigInteger factorial = BigInteger.ONE; // BigInteger es como un int pero permite más rango.
		// BigInteger.ONE inicializa factorial en 1.
		
		System.out.print("Introduce un número natural: ");
		int n = teclado.nextInt();
		// Solicita un int positivo al teclado.
		
		if (n < 0) {
			System.out.println("El número debe ser positivo.");
			teclado.close();
			return;
			// Si n es negativo, aparece el mensaje y el proceso se para ahí mismo.
		}
		
		for (int i = 2; i <= n; i++) { // El bucle se repite hasta n.
			factorial = factorial.multiply(BigInteger.valueOf(i));
			// i inicializa en 2 porque factorial ya empieza en 1 por el .ONE.
		}
		/*
		 * En cada vuelta, el valor acumulado de factorial se multiplica por i.
		 * BigInteger.valueOf(i) convierte el int i en un BigInteger, porque
		 * .multiply necesita multiplicar dos valores de tipo BigInteger.
		 */
		
		System.out.println(n + "! = " + factorial);
        teclado.close();

	}

}
