/*
 * Objetivo: Calcular y escribir la suma y el producto de los 10 primeros números naturales.
 * Autor: Yago Méndez Jiménez
 * Fecha: 22/10/2026
 */

package ejercicio9;

public class Ejercicio9 {

	public static void main(String[] args) {
		int suma = 0; // Para que empiece a sumar desde el 0.
		int producto = 1; // Para que empiece a multiplicar desde el 1.
		
		for (int i = 1; i <= 10; i++) { // Se repite 10 veces.
			suma = suma + i; // Al valor acumulado de suma se le suma i en cada vuelta.
			producto = producto * i; // Al de producto se le multiplica por i en cada vuelta.
		}
		
		System.out.println("Suma: " + suma);
		System.out.println("Producto: " + producto);

	}

}
