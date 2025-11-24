package tema4.relacion43;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

/**
 * Crea un programa que pida al usuario la hora a la que desea que suene una alarma (horas
 * y minutos) y muestre un mensaje cuando llegue la hora.
 * Nota: Este ejercicio requiere un bucle para comprobar continuamente la hora actual y
 * comparar con la hora de la alarma.
 */

public class Ejercicio5 {

	public static void main(String[] args) {
		// Declaración de variables
		Scanner teclado = new Scanner(System.in);
		boolean horaExacta = false;
		LocalTime horaDespertar;
		LocalTime horaHoy;
		
		// Entrada de datos.
		System.out.println("Soy tu reloj despertador.");
		System.out.print("Dime la hora (hh:mm) que quieres despertarte: ");
		horaDespertar = LocalTime.parse(teclado.nextLine(), DateTimeFormatter.ofPattern("HH:mm"));
		
		
		// Procesamiento de datos.
		do {
			horaHoy = LocalTime.now();
			horaHoy.format(DateTimeFormatter.ofPattern("HH:mm"));
			if (horaHoy.isAfter(horaDespertar)) {
				horaExacta = true;
				System.out.println("¡¡¡¡Riiiiiinnnnnnggggggg!!!!!");
				System.out.println("Son las " + horaDespertar + " ¡¡¡hora de despertar!!!");
			}			
		} while (!horaExacta);	
		
		teclado.close();
	}

}
