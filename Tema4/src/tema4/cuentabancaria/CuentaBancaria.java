package tema4.cuentabancaria;

/**
 * Diseña una clase de cuenta bancaria que tiene un número de cuenta, un titular, saldo e
 * interés anual. En la cuenta podemos hacer ingresos, reintegros, conocer si está o no en
 * números rojos (saldo negativo) y leer el saldo.
 */

public class CuentaBancaria {
	private String numeroCuenta;
	private String titular;
	private double saldo;
	private double interesAnual;
	
	public CuentaBancaria(String numeroCuenta, String titular, double saldo, double interesAnual) {
		this.numeroCuenta = numeroCuenta;
		this.titular = titular;
		this.saldo = saldo;
		this.interesAnual = interesAnual;
	}
	
	public double getSaldo() {
		return saldo;
	}
	
	public String getRendimientoAnual() {
		double rendimientoAnual = (this.saldo * this.interesAnual / 100);
		return "El rendimiento anual de su cuenta es " + rendimientoAnual;
	}
	
	public void ingresar(double saldo) {
		this.saldo += saldo;
	}
	
	public void reintegro(double saldoReintegrar) {
		if (this.saldo < saldoReintegrar) {
			System.out.println("Usted no tiene suficiente saldo en cuenta para poder hacer el reintegro.");
		} else {		
		this.saldo -= saldoReintegrar;
		}
	}
	
	public void numerosRojos() {
		boolean numerosRojos = false;
		if (this.saldo < 0) {
			numerosRojos = true;
		}
		if (numerosRojos == true) {
			System.out.println("Usted está en números rojos.");
		} else {
			System.out.println("Usted no está en números rojos.");
		}
	}
	
	public String toString() {
		return String.format("CuentaBancaria [numeroCuenta = %s, titular = %s, saldo = %.4f, interesAnual = %.2f\n", 
				numeroCuenta, titular, saldo, interesAnual);
	}
	
	
}