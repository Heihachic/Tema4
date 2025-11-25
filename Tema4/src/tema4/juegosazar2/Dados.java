package tema4.juegosazar2;

/**
 *  Representará una pareja de dados
 */

public class Dados {
	private String nombrePareja;
	private int numeroCaraPrimerDado;
	private int numeroCaraSegundoDado;
	
	public Dados(String nombrePareja) {
		this.nombrePareja = nombrePareja;
		this.numeroCaraPrimerDado = 1;
		this.numeroCaraSegundoDado = 1;
	}
	
	public int getNumeroCaraPrimerDado() {
		return numeroCaraPrimerDado;
	}
	
	public int getNumeroCaraSegundoDado() {
		return numeroCaraSegundoDado;
	}
	
	public int getPuntuacion() {
		return numeroCaraPrimerDado + numeroCaraSegundoDado;
	}
	
	public void lanzar() {
		int numeroAleatorioPrimerDado = (int) (Math.random() * 6) + 1;
		int numeroAleatorioSegundoDado = (int) (Math.random() * 6) + 1;
		this.numeroCaraPrimerDado = numeroAleatorioPrimerDado;
		this.numeroCaraSegundoDado = numeroAleatorioSegundoDado;
		System.out.printf("La %s ha sacado %d y %d\n",nombrePareja, numeroCaraPrimerDado, numeroCaraSegundoDado);
	}
	
	public void comprobarPuntuacion(int puntuacionSegundaPareja) {
		if (getPuntuacion() == puntuacionSegundaPareja) {
			System.out.println("Has empatado");
		} else if (getPuntuacion() < puntuacionSegundaPareja) {
			System.out.println("Ha ganado la segunda pareja");
		} else {
			System.out.println("Ha ganado la primera pareja");
		}			
	}
	
	public String toString() {
		return String.format("Dados [nombrePareja = %s, numeroCaraPrimerDado = %d, numeroCaraSegundoDado = %d]",nombrePareja, numeroCaraPrimerDado, numeroCaraSegundoDado);
	}

}
