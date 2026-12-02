/*
 * Objetivo: Array de 10 enteros con menú.
 * Autor: Yago Méndez Jiménez
 * Fecha: 19/11/2026
 */

package ejercicio12;

import java.util.Scanner;

public class Ejercicio12 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		int array[] = new int[10]; // Crear array
		char opcion; // char para las opciones del menú
		
		do {
			System.out.println("\na. Mostrar valores");
		    System.out.println("b. Introducir valor");
		    System.out.println("c. Salir");
		    System.out.print("Elige una opción: ");
		    opcion = teclado.next().charAt(0); // el usuario elige una opción
			 switch (opcion) { // decide qué hará cada opción
		        case 'a':
		        	for (int i = 0; i < array.length; i++) { // recorrer array
		        		System.out.println(array[i]); // mostrar el valor de cada posición
		        	}
		            break;
		        case 'b':
		            System.out.print("Introduce un valor V: ");
		            int v = teclado.nextInt();
		            
		            System.out.print("Introduce una posición P: ");
		            int p = teclado.nextInt();
		            
		            if (p >= 0 && p <= 9) { // Si p está entre 0 y 9 (dentro del rango)
		            	array[p] = v; // la posición p tendrá el valor v
			            System.out.println(array[p]);
		            }
		            break;
		        case 'c':
		            System.out.println("Fin del programa.");
		            break;
		        default:
		            System.out.println("Opción no válida."); // si la letra no es a, b o c
		    }
		} while (opcion != 'c'); // Se repite mientras no escoja la opción c
		
		teclado.close();

	}

}
