package tema4.entradas;

import java.util.Scanner;

public class MainZona {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		Zona zonaPrincipal = new Zona(100);
		Zona zonaTalleres = new Zona(20);
		Zona zonaVip = new Zona(10);
		boolean salir = false;
		int opcion; 
		int opcionZona = 0;
		int cantidadEntradas = 0;
		
		do {
			System.out.println();
			System.out.printf(" 1. Mostrar número de entradas disponibles.\n"
							+ " 2. Vender entradas.\n"
							+ " 3. Salir.\n"
							+ "Elija una opción: ");
			opcion = Integer.parseInt(teclado.nextLine());
			System.out.println();
			
			switch (opcion) {
			case 1:
				System.out.println("En la zona principal quedan " + zonaPrincipal.getNumeroEntradasDisponibles());
				System.out.println("En la zona talleres quedan " + zonaTalleres.getNumeroEntradasDisponibles());
				System.out.println("En la zona vip quedan " + zonaVip.getNumeroEntradasDisponibles());
				break;
			case 2:
				System.out.printf(" 1. Zona Principal.\n"
								+ " 2. Zona Talleres.\n"
								+ " 3. Zona Vip\n");
				System.out.print("¿De qué zona quieres las entradas? Elija una opción: ");				
				opcionZona = Integer.parseInt(teclado.nextLine());
				System.out.print("¿Cuantas entradas quieres? ");
				cantidadEntradas = Integer.parseInt(teclado.nextLine());
				System.out.println();
				switch (opcionZona) {
				case 1:
					System.out.println("Se han vendido " + zonaPrincipal.vender(cantidadEntradas) + " entradas.");
					break;
				case 2:
					System.out.println("Se han vendido " + zonaTalleres.vender(cantidadEntradas) + " entradas.");
					break;
				case 3:
					System.out.println("Se han vendido " + zonaVip.vender(cantidadEntradas) + " entradas.");
					break;
				default:
					System.out.println("ERROR, la opción introducida no es válida.");
				}				
				break;
			case 3:
				System.out.println("¡Hasta pronto!");
				salir = true;
				break;
			default:
				System.out.println("ERROR, la opción introducida no es válida.");
			}
		} while (!salir);
		teclado.close();
	}

}
