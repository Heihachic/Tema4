package tema4.pizzeria;

/**
 *  Crea la clase Pizza con los atributos y métodos necesarios. Sobre cada pizza se necesita
 *  saber el tamaño (mediana o familiar), el tipo (margarita, cuatro quesos o funghi) y su
 *  estado (crea un enum con PEDIDA o SERVIDA). La clase debe recordar si la pizza ha
 *  sido ya servida. Siempre que se crea una pizza nueva, su estado es PEDIDA.
 */

public class Pizza {
	private String tamanyo;
	private String tipo;
	private Estado estado;
	
	public Pizza(String tipo, String tamanyo) {
		this.tamanyo = tamanyo;
		this.tipo = tipo;
		this.estado = Estado.PEDIDA;
	}
	
	public void sirve() {
		if (estado == Estado.PEDIDA) {
			this.estado = Estado.SERVIDA;
		} else {
			System.out.println("La pizza " + tipo + " " + tamanyo + " se ha servido.");
		}
	}
	
	public String toString() {
		return String.format("Pizza %s %s, %s\n", tipo, tamanyo, estado);
	}
}
