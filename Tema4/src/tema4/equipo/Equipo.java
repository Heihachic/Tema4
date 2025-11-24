package tema4.equipo;

public class Equipo {
	private String nombre;
	private int puntos;
	private int golesFavor;
	private int golesContra;
	
	
	public Equipo(String nombre) {
		this.nombre = nombre;
		this.puntos = 0;
		this.golesFavor = 0;
		this.golesContra = 0;
	}


	public String getNombre() {
		return nombre;
	}


	public void setPuntos(int puntos) {
		this.puntos = puntos;
	}


	public void setGolesFavor(int golesFavor) {
		this.golesFavor = golesFavor;
	}


	public void setGolesContra(int golesContra) {
		this.golesContra = golesContra;
	}


	public void partido(int golesFavor, int golesContra) {
		if (golesFavor == golesContra) {
			setPuntos(this.puntos + 1);
		} else if (golesFavor > golesContra) {
			setPuntos(this.puntos + 3);
		}
		setGolesFavor(this.golesFavor + golesFavor);
		setGolesContra(this.golesContra + golesContra);	
	}
	
	public String toString() {
		return "El equipo " + nombre + " suma " + puntos + " puntos, lleva " + golesFavor + " goles a favor y " + golesContra + " goles en contra.\n";
	}
	
	
	

}
