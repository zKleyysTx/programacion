/*
 * Objetivo: Solicitar datos al usuario y utilizar operadores para que el programa
 * muestre una ficha al usuario.
 * Autor: Yago Méndez Jiménez
 * Fecha: 01/10/2026
 */

package ejercicio1;

import java.util.Scanner;

public class Ejercicio1 {

	public static void main(String[] args) {
Scanner teclado = new Scanner(System.in);
		
		String nombre;
		System.out.print("Nombre: ");
		nombre = teclado.nextLine();
		
		String apellidos;
		System.out.print("Apellidos: ");
		apellidos = teclado.nextLine();
		
		String fechaNac;
		System.out.print("Fecha Nacimiento: ");
		fechaNac = teclado.nextLine();
		
		double salBruto;
		System.out.print("Salario bruto: ");
		salBruto = teclado.nextInt();
		
		byte años;
		System.out.print("Años trabajando en la empresa: ");
		años = teclado.nextByte();
		
		double salNeto;
		salNeto = salBruto - (salBruto * 0.15); // salNeto = salBruto - 15% del bruto por IRPF
		
		double aumento;
		aumento = años * (salBruto * 0.02); // aumento = años * el 2% de salBruto
		
		double salTotal;
		salTotal = salBruto + aumento;
		
		System.out.println("Estimado " + nombre + " " + apellidos + ", su salario bruto es "
		+ salBruto + ", teniendo en \ncuenta un IRPF del 15% su salario neto es "
		+ salNeto + "." + " \n\nDebido a sus " + años + 
		" años trabajando en la empresa su salario se incrementará un 2% por cada año.\n"
		+ "El aumento es de " + aumento + " y el salario total es " + salTotal + ".");
		
		teclado.close();

	}

}
