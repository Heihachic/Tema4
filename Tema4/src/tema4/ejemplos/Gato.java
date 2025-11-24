package tema4.ejemplos;

/**
 * Clase de prueba para aprender a definir clases de objejos.
 * 
 * Representa a un gato ficticio.
 */

public class Gato {
	// Atributos o variables de instancia
	private String nombre;
	private String color;
	private String raza;
	private Sexo sexo;
	private int peso;
	
	// Constructor
	/**
	 * Construye un nuevo gato a partir de los datos
	 * @param nombre del gato
	 * @param color del gato
	 * @param raza del gato
	 * @param sexo del gato
	 * @param peso del gato
	 */
	
	public Gato(String nombre, String color, String raza) {
		this.nombre = nombre;
		this.color = color;
		this.raza = raza;
		this.sexo = null;
		this.peso = 5;
	}
	
	// Getter y Setter
	
	/**
	 * Permite conocer el nombre del gato
	 * @return devuelve el nombre
	 */
	
	public String getNombre() {
		return nombre;
	}

	/**
	 * Setter para modificar el nombre del gato
	 * @param nombre del gato
	 */

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	/**
	 * Permite conocer el color del gato
	 * @return devuelve el color
	 */

	public String getColor() {
		return color;
	}

	/**
	 * Permite modificar el color del gato
	 * @param color del gato
	 */

	public void setColor(String color) {
		this.color = color;
	}

	/**
	 * Permite conocer la Raza del gato
	 * @return devuelve la raza
	 */

	public String getRaza() {
		return raza;
	}

	/**
	 * Permite modificar la raza del gato
	 * @param raza del gato
	 */

	public void setRaza(String raza) {
		this.raza = raza;
	}

	/**
	 * Setter que permite actualizar el peso del gato
	 * @param peso es un double.
	 */
	
	public void setPeso(int peso) {
		this.peso = peso;
	}
	
	/**
	 * Permite conocer el peso de un gato.
	 * @return devuelve el peso.
	 */

	public int getPeso( ) {
		return peso;
	}
	
	/**
	 * Setter que permite actualizar el sexdo del gato
	 * @param sexo es un Enum.
	 */
	
	public void setSexo(Sexo sexo) {
		this.sexo = sexo;
	}
	
	/**
	 * Permite conocer el sexo del gato
	 * @return devuelve el sexo
	 */
	
	public Sexo getSexo() {
		return sexo;
	}
	
	/**
	 * Devuelve una cadena de caracteres con los datos del gato
	 * para poder visualizarlo en pantalla.
	 */
	
	// Otros métodos
	
	/**
	 * Aumeta el peso del gato en los gramos especificados.
	 * @param gramos que ingiere el gato.
	 */
	
	public void comer(int gramos) {
		this.peso += gramos;
	}
	
	/**
	 * Disminuye el peso del gato en 10 gramos por cada hora de ejercicio
	 * @param minutos que está haciendo ejercicio.
	 */
	
	public void correr(int minutos) {
		this.peso -= 10 * minutos / 60;
		if (this.peso < 0) {
			this.peso = 0;
		}
	}
	
	/**
	 * Imprime !Miau¡
	 */
	
	public void maullar() {
		System.out.println(" !Miau¡ ");
	}
	
	/**
	 * Imprime un saludo más el nombre del gato.
	 */
	
	public void saludar() {
		System.out.printf("¡Hola! Me llamo %s\n", this.nombre);
	}
	
	// Metodo toString
	
	public String toString() {
		return "Gato[nombre = " + nombre + ", color = " + color + ", raza = " + raza + ", sexo = " + sexo + ", peso = " + peso + "]";
	}
	
	

}
