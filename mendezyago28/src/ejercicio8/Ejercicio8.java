/*
 * Objetivo: Aplicación de senderismo.
 * Autor: Yago Méndez Jiménez
 * Fecha: 18/10/2026
 */

package ejercicio8;

import java.util.Scanner;

public class Ejercicio8 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		System.out.print("Nombre: ");
		String nombre = teclado.nextLine();
		
		System.out.print("Apellidos: ");
		String apellidos = teclado.nextLine();
		
		System.out.print("Edad: ");
		int edad = teclado.nextInt();
	
		while (edad <= 17 || edad >= 45) { // Mientras se cumpla alguna de estas condiciones
            System.out.println("Esa edad no es correcta");
            System.out.print("Edad: ");
            edad = teclado.nextInt();
        }
		
		System.out.print("Número rutas realizadas: ");
		int rutas = teclado.nextInt();
		
		System.out.print("Distancia última ruta: ");
		double ultimaRuta = teclado.nextDouble();
		
		// Acumuladores
		double sumaDistancias = 0;
        double distanciaMasLarga = 0;
        String ciudadRutaMasLarga = "";
        
        for (int i = 1; i <= 5; i++) { // Se repetirá 5 veces
            System.out.println("\n\nCaminata " + i);

            System.out.print("Distancia: ");
            double distancia = teclado.nextDouble();

            System.out.print("Número de participantes: ");
            int participantes = teclado.nextInt();
            
            teclado.nextLine(); // Solucionar bug del intro

            System.out.print("Ciudad: ");
            String ciudad = teclado.nextLine();

            sumaDistancias = sumaDistancias + distancia; // Se suman las distancias

            if (i == 1 || distancia > distanciaMasLarga) {
                distanciaMasLarga = distancia;
                ciudadRutaMasLarga = ciudad;
                /*
                 * Si es la primera distancia introducida o distancia es mayor que
                 * distanciaMasLarga, distanciaMasLarga tendrá el valor de distancia,
                 * y ciudadRutaMasLarga será la de esa ciudad.
                 */
            }
        }
        
        double distanciaMedia = sumaDistancias / 5;
        
        System.out.println("\n--------------------------------------------------------");
        System.out.println("Nombre: " + nombre + " " + apellidos);
        System.out.println("Edad: " + edad);
        System.out.println("Número de rutas realizadas: " + rutas);
        System.out.printf("Distancia media (5 últimas rutas): %.2f%n", distanciaMedia);
        System.out.println("Distancia más larga de las últimas 5 rutas: "
                + distanciaMasLarga);
        System.out.println("Ciudad de la ruta más larga: " + ciudadRutaMasLarga);
        System.out.println("--------------------------------------------------------");

        teclado.close();

	}

}
