/*
 * Objetivo: Pedir 10 números y media.
 * Autor: Yago Méndez Jiménez
 * Fecha: 18/10/2026
 */

package ejercicio5;

import java.util.Scanner;

public class Ejercicio5 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		// Acumuladores
		double sumaPositivos = 0;
        double sumaNegativos = 0;
        int cantidadPositivos = 0;
        int cantidadNegativos = 0;
        int cantidadCeros = 0;

        // Entrada
        for (int i = 1; i <= 10; i++) { // Se repetirá 10 veces
            System.out.print("Introduce el número " + i + ": ");
            double numero = teclado.nextDouble(); // Introduce un número

            if (numero > 0) { // Si numero es positivo
                sumaPositivos = sumaPositivos + numero;
                cantidadPositivos++;
            } else if (numero < 0) { // Si numero es negativo
                sumaNegativos = sumaNegativos + numero;
                cantidadNegativos++;
            } else { // Si no se cumple ninguna condición (es 0)
                cantidadCeros++;
            }
        }

        // Salida
        if (cantidadPositivos > 0) { // Si hay positivos
            System.out.println("Media de los positivos: "
                    + (sumaPositivos / cantidadPositivos));
        } else { // Si no hay
            System.out.println("No se introdujeron números positivos.");
        }

        if (cantidadNegativos > 0) { // Si hay negativos
            System.out.println("Media de los negativos: "
                    + (sumaNegativos / cantidadNegativos));
        } else { // Si no hay
            System.out.println("No se introdujeron números negativos.");
        }

        System.out.println("Cantidad de ceros: " + cantidadCeros); // Mostrar los ceros

        teclado.close();

	}

}
