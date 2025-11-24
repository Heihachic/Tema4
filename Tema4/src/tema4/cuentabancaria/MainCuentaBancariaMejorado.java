package tema4.cuentabancaria;

import java.util.Scanner;

public class MainCuentaBancariaMejorado {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		CuentaBancaria cuentaBancaria1 = new CuentaBancaria("1234 5678 1234 5678 1234", "Francisco Pérez", 5000.00, 2.5);
		CuentaBancaria cuentaBancaria2 = new CuentaBancaria("9999 5678 8888 5678 1234", "Antonio Martínez", 7000.00, 2.5);
		int opcion;
		int opcionCuenta;
		boolean salir = false;
		double importeIngresar, importeReintegrar, importeTraspasar;
		
		do {
			System.err.println();
			System.out.println("CUENTAS BANCARIAS\n"
						     + "=================\n"
						     + "1.  Ver saldo de cuenta1.\n"
						     + "2.  Ver saldo de cuenta2.\n"
						     + "3.  Ingresar importe en cuenta1.\n"
						     + "4.  Ingresar importe en cuenta2.\n"
						     + "5.  Reintegrar cantidad de cuenta1.\n"
						     + "6.  Reintegrar cantidad de cuenta2.\n"
						     + "7.  ¿Está la cuenta1 en números rojos?\n"
						     + "8.  ¿Está la cuenta2 en números rojos?\n"
						     + "9.  Trasferir importe entre cuentas.\n"
						     + "10. Salir.\n");
			System.out.print("Elija una opción: ");
			opcion = Integer.parseInt(teclado.nextLine());
			System.out.println();
			switch (opcion) {
			case 1:
				System.out.println("El saldo de la cuenta uno es " + cuentaBancaria1.getSaldo() + " €");
				System.out.println();
				break;
			case 2:
				System.out.println("El saldo de la cuenta dos es " + cuentaBancaria2.getSaldo() + " €");
				System.out.println();
				break;
			case 3:
				System.out.print("¿Qué importe desea ingresar? ");
				importeIngresar = Double.parseDouble(teclado.nextLine());
				cuentaBancaria1.ingresar(importeIngresar);
				System.out.println();
				System.out.println("El importe ha sido ingresado en la cuenta uno.");
				System.out.println();
				break;
			case 4:
				System.out.print("¿Qué importe desea ingresar? ");
				importeIngresar = Double.parseDouble(teclado.nextLine());
				cuentaBancaria2.ingresar(importeIngresar);
				System.out.println();
				System.out.println("El importe ha sido ingresado en la cuenta uno.");
				System.out.println();
				break;
			case 5:
				System.out.print("¿Qué importe desea reintegrar? ");
				importeReintegrar = Double.parseDouble(teclado.nextLine());
				cuentaBancaria1.reintegro(importeReintegrar);
				System.out.println();
				break;
			case 6:
				System.out.print("¿Qué importe desea reintegrar? ");
				importeReintegrar = Double.parseDouble(teclado.nextLine());
				cuentaBancaria2.reintegro(importeReintegrar);
				System.out.println();
				break;
			case 7:
				cuentaBancaria1.numerosRojos();
				System.out.println();
				break;
			case 8:
				cuentaBancaria2.numerosRojos();
				System.out.println();
				break;
			case 9:
				System.out.println("1. Traspasar de cuenta uno a cuenta dos.\n"
								 + "2. Traspasar de cuenta dos a cuenta uno.");
				System.out.print("Elija una opción: ");
				opcionCuenta = Integer.parseInt(teclado.nextLine());
				System.out.println();
				System.out.print("¿Qué cantidad quiere traspasar? ");
				importeTraspasar = Double.parseDouble(teclado.nextLine());
				System.out.println();
				switch (opcionCuenta) {
				case 1:
					if (cuentaBancaria1.getSaldo() < importeTraspasar) {
						System.out.println("Usted no tiene suficiente saldo para hacer el traspaso.");
						System.out.println();
					} else {
						cuentaBancaria1.reintegro(importeTraspasar);
						cuentaBancaria2.ingresar(importeTraspasar);
						System.out.println("Se ha realizado el traspaso de " + importeTraspasar + " €");
						System.out.println();
					}
					break;
				case 2:
					if (cuentaBancaria2.getSaldo() < importeTraspasar) {
						System.out.println("Usted no tiene suficiente saldo para hacer el traspaso.");
						System.out.println();
					} else {
						cuentaBancaria2.reintegro(importeTraspasar);
						cuentaBancaria1.ingresar(importeTraspasar);
						System.out.println("Se ha realizado el traspaso de " + importeTraspasar + " €");
						System.out.println();
					}
					break;
				default:
					System.out.println("ERROR, la opción elejida no es válida.");
					System.out.println();
				}
				break;
			case 10:
				System.out.println("¡Hasta pronto!");
				System.out.println();
				salir = true;
				break;
			default:
				System.out.println("ERROR, la opción elejida no es válida.");
				System.out.println();
			}
		} while (!salir);
		
		teclado.close();
	}

}
