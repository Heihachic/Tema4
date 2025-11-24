package tema4.relacion43;

import java.util.Locale;
import java.util.Scanner;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

/**
 * Crea un programa que pida al usuario una hora en formato de 12 horas (por ejemplo,
 * 10:30 AM) y la convierta al formato de 24 horas (10:30).
 */

public class Ejercicio6 {

	public static void main(String[] args) {
		// Declaración de variables.
		Scanner teclado = new Scanner(System.in);		
		String horaIntroducidaEn12Texto; 
		String horaIntroducidaEn24Texto;
				
		// Entrada de datos.
		System.out.print("Introduce una hora (hh:mm) en formato 12h indicando AM o PM dependiendo de si es por la mañana o por la tarde: ");
		horaIntroducidaEn12Texto = teclado.nextLine().toUpperCase();
		
		// Procesamiento de datos
		DateTimeFormatter formato12 = DateTimeFormatter.ofPattern("hh:mm a", Locale.ENGLISH);
		DateTimeFormatter formato24 = DateTimeFormatter.ofPattern("HH:mm");
		LocalTime horaIntroducidaEn12 = LocalTime.parse(horaIntroducidaEn12Texto, formato12);
		horaIntroducidaEn24Texto = horaIntroducidaEn12.format(formato24);
		LocalTime horaIntroducidaEn24 = LocalTime.parse(horaIntroducidaEn24Texto);
		
		// Salida de datos
		System.out.println();
		System.out.println("La hora introducida " + horaIntroducidaEn12Texto + " en formato 12h\n"
						 + "es ahora " + horaIntroducidaEn24 + " en formato 24h.");
		
		teclado.close();

	}

}
