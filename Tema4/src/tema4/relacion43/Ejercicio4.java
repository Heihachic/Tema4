package tema4.relacion43;

import java.time.Duration;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

/**
 * Crea un programa que pida al usuario la hora de inicio y finalización de un evento (horas
 * y minutos) y calcule la duración del evento en horas y minutos.
 */

public class Ejercicio4 {

	public static void main(String[] args) {
		// Declaración de variables.
		Scanner teclado = new Scanner(System.in);
		LocalTime horaComienzo, horaFin;
			
		// Entrada de datos
		System.out.println("Vamos a calcular la duración de un evento");
		System.out.print("Dinos la hora (hh:mm) de comienzo: ");
		horaComienzo = LocalTime.parse(teclado.nextLine(), DateTimeFormatter.ofPattern("HH:mm"));		
		System.out.print("Dinos la hora (hh:mm) de fin: ");
		horaFin = LocalTime.parse(teclado.nextLine(), DateTimeFormatter.ofPattern("HH:mm"));
				
		// Procesamiento y salida de datos.
		Duration duracion = Duration.between(horaComienzo, horaFin);
		System.out.print((duracion.getSeconds() / 3600) + " horas " + ((duracion.getSeconds() % 3600) / 60) + " minutos.");
		teclado.close();
	}

}
