package tema4.relacion43;

import java.time.LocalDate;
import java.time.Period;
import java.util.Scanner;

/**
 * Crea un programa que pida al usuario su fecha de nacimiento y determine si tiene la edad
 * mínima legal para conducir.
 */

public class Ejercicio3 {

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
		if (anyos.getYears() < 18) {
			System.out.println("Usted no tiene edad para conducir.");
		} else {
			System.out.println("Usted tiene edad suficiente para conducir.");
		}
		teclado.close();
	}

}
