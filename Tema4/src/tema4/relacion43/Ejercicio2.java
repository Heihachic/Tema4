package tema4.relacion43;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

/**
 * Crea un programa que pida al usuario una fecha futura (día, mes y año) y calcule cuántos
 * días faltan para esa fecha.
 */

public class Ejercicio2 {

	public static void main(String[] args) {
		// Declaración de variables.
		Scanner teclado = new Scanner(System.in);
		int diaFuturo, mesFuturo, anyoFuturo;
		long diasFaltantes;
		
		// Entrada de datos.
		System.out.println("Vamos a calcular cuentos días quedan hasta una fecha introducida por usted.");
		System.out.print("Dinos el día: ");
		diaFuturo = Integer.parseInt(teclado.nextLine());
		System.out.print("Dinos el mes: ");
		mesFuturo = Integer.parseInt(teclado.nextLine());
		System.out.print("Dinos el año: ");
		anyoFuturo = Integer.parseInt(teclado.nextLine());
		
		// Procesamiento de datos
		LocalDate fechaFutura = LocalDate.of(anyoFuturo, mesFuturo, diaFuturo);
		LocalDate fechaHoy = LocalDate.now();
		diasFaltantes = ChronoUnit.DAYS.between(fechaHoy, fechaFutura);
	
		// Salida de datos.
		System.out.println("Faltan " + diasFaltantes + " dias.");		
		teclado.close();
	}

}
