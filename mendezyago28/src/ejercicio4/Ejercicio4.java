/*
 * Objetivo: Solicitar valores positivos hasta 0 con while.
 * Autor: Yago Méndez Jiménez
 * Fecha: 15/10/2026
 */

package ejercicio4;

import java.util.Scanner;

public class Ejercicio4 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		int valor;
        int suma = 0;
        int cantidad = 0;

        System.out.print("Introduce un valor positivo (0 para terminar): ");
        valor = teclado.nextInt();

        while (valor != 0) { // Mientras valor no sea 0
            if (valor > 0) { // Si valor es positivo
                suma = suma + valor; // Se van sumando los valores en el acumulador suma
                cantidad++; // Se incrementa 1 por cada positivo
            }

            System.out.print("Introduce un valor positivo (0 para terminar): ");
            valor = teclado.nextInt();
        }

        System.out.println("\nCantidad de números mayores que 0: " + cantidad);

        if (cantidad > 0) { // Si cantidad tiene positivos acumulados
            double media = (double) suma / cantidad; // Casting a double para que salga con decimales.
            System.out.println("Media: " + media);
        } else {
            System.out.println("No se introdujeron números positivos, así que no se puede calcular la media.");
        }

        teclado.close();

	}

}
