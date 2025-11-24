package tema4.equipo;

import java.util.Scanner;

public class MainEquipo {

	public static void main(String[] args) {
		Equipo betis = new Equipo("Betis");
		Equipo sevilla = new Equipo("Sevilla");
		Scanner teclado = new Scanner(System.in);
		int opcion;
		boolean salir = false;
		int golesSevilla = 0;
		int golesBetis = 0;
		
		do {
			System.out.println();
			System.out.println("1. Ver datos de los equipos.\n"
							 + "2. Introducir datos del partido.\n"
							 + "3. Salir.\n");
			System.out.print("Elija una opción: ");
			opcion = Integer.parseInt(teclado.nextLine());
			System.out.println();
			switch (opcion) {
			case 1:
				System.out.println(betis.toString()); 
				System.out.println(sevilla.toString());
				break;
			case 2:
				System.out.println("Primer equipo " + sevilla.getNombre());
				System.out.print("¿Cuántos goles han marcado? ");
				golesSevilla = Integer.parseInt(teclado.nextLine());
				System.out.println("Segundo equipo " + betis.getNombre());
				System.out.print("¿Cuántos goles han marcado? ");
				golesBetis = Integer.parseInt(teclado.nextLine());
				System.out.println();
				betis.partido(golesBetis, golesSevilla);
				sevilla.partido(golesSevilla, golesBetis);
				break;
			case 3:				
				System.out.println("¡Hasta pronto!");
				salir = true;				
				break;
			default:
				System.out.println("ERROR, la opción introducida no es válida.");
				System.out.println();
			}			
		} while (!salir); 
		
		teclado.close();
	}

}
