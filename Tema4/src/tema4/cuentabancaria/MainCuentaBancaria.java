package tema4.cuentabancaria;

public class MainCuentaBancaria {

	public static void main(String[] args) {
		// Se crea una cuenta bancaria.
		CuentaBancaria cuentaBancaria1 = new CuentaBancaria("1234 5678 1234 5678 1234", "Francisco Perez", 5000.00, 2.5);
		System.out.println(cuentaBancaria1);
		
		// Se hace un ingreso de 1500.
		cuentaBancaria1.ingresar(1500);
		System.out.println(cuentaBancaria1);
		
		// Se consulta el saldo.
		cuentaBancaria1.getSaldo();
		System.out.println(cuentaBancaria1);
		
		// Se hace un reintegro de 250.
		cuentaBancaria1.reintegro(250);
		cuentaBancaria1.getSaldo();
		System.out.println(cuentaBancaria1);
		
		
		// Se hace un reintegro de 7000
		cuentaBancaria1.reintegro(7000);
		
		// Se mira si esta en números rojos
		cuentaBancaria1.numerosRojos();
		
		// Se mira el rendimiento anual de la cuenta
		cuentaBancaria1.getRendimientoAnual();		

	}

}
