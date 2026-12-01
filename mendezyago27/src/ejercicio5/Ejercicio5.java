/*
 * Objetivo: Hacer una calculadora.
 * Autor: Yago Méndez Jiménez
 * Fecha: 15/10/2026
 */

package ejercicio5;

import java.util.Scanner;

public class Ejercicio5 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		// Números a operar
		System.out.print("Introduzca el valor 1: ");
        double num1 = teclado.nextDouble();

        System.out.print("Introduzca el valor 2: ");
        double num2 = teclado.nextDouble();

        System.out.println("Indique la operación que quiere realizar (Inserte un número):");
        System.out.println("(1) Suma");
        System.out.println("(2) Resta");
        System.out.println("(3) Multiplicación");
        System.out.println("(4) División");
        int opcion = teclado.nextInt(); // Elegir opción

        double resultado;
        
        switch (opcion) { // Según la opción que elija, se ejecutará una operación
        case 1:
        	resultado = num1 + num2;
        	System.out.println("Resultado: " + resultado);
            break;
        case 2:
            resultado = num1 - num2;
            System.out.println("Resultado: " + resultado);
            break;
        case 3:
            resultado = num1 * num2;
            System.out.println("Resultado: " + resultado);
            break;
        case 4:
        	if (num2 != 0) { // num2 no puede ser 0, porque no se puede dividir entre 0
        		resultado = num1 / num2;
                System.out.println("Resultado: " + resultado);
        	} else {
        		System.out.println("Error: no se puede dividir entre 0.");
        	}
        	break;
        default:
        	System.out.println("Opción no válida.");
        }
        
        teclado.close();

	}

}
