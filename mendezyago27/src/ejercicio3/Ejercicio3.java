/*
 * Objetivo: Indicar calificación correspondiente.
 * Autor: Yago Méndez Jiménez
 * Fecha: 15/10/2026
 */

package ejercicio3;

import java.util.Scanner;

public class Ejercicio3 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		int nota;
		
		System.out.print("Introduce una nota entera de 0 a 10: ");
		nota = teclado.nextInt();
		
		switch (nota) {
		case 0: // Si el usuario introduce un 0, muestra este mensaje
            System.out.println("Calificación: 0");
            break; // break hace que se salga del switch y no siga
        case 1:
            System.out.println("Calificación: 1");
            break;
        case 2:
            System.out.println("Calificación: 2");
            break;
        case 3:
            System.out.println("Calificación: 3");
            break;
        case 4:
            System.out.println("Calificación: 4");
            break;
        case 5:
            System.out.println("Calificación: 5");
            break;
        case 6:
            System.out.println("Calificación: 6");
            break;
        case 7:
            System.out.println("Calificación: 7");
            break;
        case 8:
            System.out.println("Calificación: 8");
            break;
        case 9:
            System.out.println("Calificación: 9");
            break;
        case 10:
            System.out.println("Calificación: 10");
            break;
        default: // Si introduce una nota diferente a las de case, aparece este mensaje
            System.out.println("La nota introducida es incorrecta.");
		}
		
		teclado.close();

	}

}
