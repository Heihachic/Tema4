package tema4.juegosazar;

/**
 *  Debe representar un dado que nos permita realizar lanzamientos.
 */

public class Dado {
	private int numeroCara;
	
	public Dado() {
		this.numeroCara = 1;
	}
	
	public int getNumeroCara() {
		return numeroCara;
	}
	
	public String lanzar() {
		int numeroAleatorio = (int) (Math.random() * 6) + 1;
		this.numeroCara = numeroAleatorio;
		return String.format("Has sacado %d", numeroCara);
	}
	
	public String toString() {
		return String.format("Dado [numeroCara = %d]", numeroCara);
	}
}
