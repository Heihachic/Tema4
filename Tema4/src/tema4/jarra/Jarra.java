package tema4.jarra;

/**
 * Esta clase representa una jarra, con la que se pueden hacer
 * varias funcionalidades.
 */

public class Jarra {
	// Declaración de variables	
	private int capacidadMaxima;
	private int contenidoActual;
	
	// Constructor
	
	/**
	 * Método constructor de la clase Jarra.	
	 * @param capacidadMaxima es la capacidad Máxima de la Jarra.
	 */		
	public Jarra(int capacidadMaxima) {		
		this.capacidadMaxima = capacidadMaxima;
		this.contenidoActual = 0;
	}
	// Getters
		
	/**
	 * Métodos Get para obtener capacidad máxima de la Jarra.
	 * @return capacidad máxima de la Jarra.
	 */
	public int getCapacidadMaxima() {
		return capacidadMaxima;
	}
	
	/**
	 * Métodos Get para obtener contenido total de la Jarra.
	 * @return contenido total de la Jarra.
	 */
	public int getContenidoActual() {
		return contenidoActual;
	}
	
	// Métodos
	
	/**
	 * Método para llenar totalmente la jarra.
	 */
	public void llenar() {
		this.contenidoActual = this.capacidadMaxima;
	}
	
	/**
	 * Método para vaciar totalmente la jarra.
	 */
	public void vaciar() {
		this.contenidoActual = 0;
	}
	
	/**
	 * Rellena la jarra con la cantidad indicada de litros. Si la
	 * cantidad es mayor que la capacidad de la jarra, se llena completamente y se
	 * devuelven los litros que hayan sobrado.
	 * @param cantidadLitros que se quieren rellenar.
	 * @return cantidad de litros que han sobrado después de verter.
	 */
	public int rellenar(int cantidadLitros) {
		int sobrante;
		if (cantidadLitros > this.capacidadMaxima) {
			sobrante = (cantidadLitros + contenidoActual) - capacidadMaxima;
			this.contenidoActual = capacidadMaxima;
		} else {
			this.contenidoActual = cantidadLitros;
			sobrante = 0;
		}
		return sobrante;
	}
	
	/**
	 * Vierte de la jarra la cantidad indicada de litros. Si la cantidad
	 * es mayor que el contenido de la jarra, se vierte todo lo que hay y devuelve los litros
	 * que no haya podido verter.
	 * @param cantidadLitros es la cantidad de litros que se quieren verter.
	 * @return cantidad de litros que no se han podido verter.
	 */
	public int verter(int cantidadLitros) {
		int faltante;
		if (cantidadLitros > this.contenidoActual) {
			faltante = cantidadLitros - contenidoActual;
			this.contenidoActual = 0;			
		} else {
			this.contenidoActual -= cantidadLitros;
			faltante = 0;
		}
		return faltante;
	}
	
	/**
	 * Pasa a otra jarra la cantidad indicada de litros.
	 * Se traspasarán únicamente los litros que se puedan: nunca más de los que hay en la
	 * jarra origen ni más de los que cojan en la jarra destino. Este método devolverá la
	 * cantidad de litros que se hayan podido traspasar.
	 * @param otraJarra es la jarra donde se quieren traspasar los litros
	 * @param cantidadLitros es la cantidad de litros que se quieren traspasar
	 * @return cantidad de litros traspasados
	 */
	public int traspasar(Jarra otraJarra, int cantidadLitros) {
		int litrosTraspasados;
		if (this.contenidoActual == 0 || this.contenidoActual < cantidadLitros) {
			litrosTraspasados = this.contenidoActual;
			this.contenidoActual = 0;			
		} else if (cantidadLitros > (otraJarra.capacidadMaxima - otraJarra.contenidoActual)){
			litrosTraspasados = otraJarra.capacidadMaxima - otraJarra.contenidoActual;
			otraJarra.contenidoActual = otraJarra.capacidadMaxima;
			this.contenidoActual -= cantidadLitros;			
		} else {
			this.contenidoActual -= cantidadLitros;
			otraJarra.contenidoActual += cantidadLitros;
			litrosTraspasados = cantidadLitros;
		}
		return litrosTraspasados;
	}
	
	// Método toString
	
	/**
	 * Método toString, devuelve un String con los atributos de la clase.
	 */	
	public String toString() {
		return String.format("capacidadMaxima = %d, contenidoActual = %d\n", capacidadMaxima, contenidoActual);		
	}
	
}
