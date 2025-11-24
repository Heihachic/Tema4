package tema4.relacion43;

import java.time.LocalDate;
import java.time.Period;
import java.util.Scanner;

/**
 * Crea un programa que pida al usuario su fecha de nacimiento (día, mes y año) y calcule su
 * edad en años completos.
 */

public class Ejercicio1 {

	public static void main(String[] args) {
		// Declaración de variables.
		Scanner teclado = new Scanner(System.in);
		int diaNacimiento, mesNacimiento, anyoNacimiento;
		
		// Entrada de datos.
		System.out.println("Vamos a calcular tú edad a partir de tu fecha de nacimiento.");
		System.out.print("Dinos el día: ");
		diaNacimiento = Integer.parseInt(teclado.nextLine());
		System.out.print("Dinos el mes: ");
		mesNacimiento = Integer.parseInt(teclado.nextLine());
		System.out.print("Dinos el año: ");
		anyoNacimiento = Integer.parseInt(teclado.nextLine());
		
		// Procesamiento de datos
		LocalDate fechaNacimiento = LocalDate.of(anyoNacimiento, mesNacimiento, diaNacimiento);
		LocalDate fechaHoy = LocalDate.now();
		Period anyos = Period.between(fechaNacimiento, fechaHoy);
	
		// Salida de datos.
		System.out.println("Usted tiene " + anyos.getYears() + " años.");		
		teclado.close();
	}

}
