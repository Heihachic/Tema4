package tema4.entradas;

/**
 *  Queremos gestionar la venta de entradas (no numeradas) de la Feria de FP Dual
 *  ExpoDAW que tiene 3 zonas, la sala principal con 100 entradas disponibles, la zona de
 *  talleres con 20 entradas disponibles y la zona VIP con 10 entradas disponibles. Hay que
 *  controlar que existen entradas antes de venderlas.
 */

public class Zona {
	private int numeroEntradasDisponibles;
	
	public Zona(int numeroEntradasDisponibles) {
		this. numeroEntradasDisponibles = numeroEntradasDisponibles;
	}
	 
	public int getNumeroEntradasDisponibles() {
		return numeroEntradasDisponibles;
	}
	 
	 /**
	 * Vende un número de entradas.
	 * Comprueba si quedan entradas libres antes de realizar la venta.
	 * Devuelve el número de entradas que se han podido vender.
	 */
	 
	 public int vender(int numeroEntradas) {
		 int numeroEntradasVendidas = 0;
		 if (this.numeroEntradasDisponibles == 0) {
			 return numeroEntradasVendidas;
		 } else if (this.numeroEntradasDisponibles < numeroEntradas) {
			 numeroEntradasVendidas = this.numeroEntradasDisponibles;
			 this.numeroEntradasDisponibles = 0;
			 return numeroEntradasVendidas;
		 } else {
			 numeroEntradasVendidas = numeroEntradas;
			 this.numeroEntradasDisponibles -= numeroEntradasVendidas;
			 return numeroEntradasVendidas;
		 }		 
	 }
}
