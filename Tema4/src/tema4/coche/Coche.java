package tema4.coche;

public class Coche {
	private int litrosCombustible;
	private int fila;
	private int columna;
	private int orientacion;
	private SentidoMarcha sentidoMarcha;
	private int velocidad;
	
	public Coche(int litrosCombustible, int fila, int columna) {		
		this.litrosCombustible = litrosCombustible;
		this.fila = fila;
		this.columna = columna;
		this.orientacion = 0;
		this.sentidoMarcha = SentidoMarcha.ADELANTE;
		this.velocidad = 0;	
	}

	public int getOrientacion() {
		return orientacion;
	}

	public void setOrientacion(int orientacion) {
		this.orientacion = orientacion;
	}

	public SentidoMarcha getSentidoMarcha() {
		return sentidoMarcha;
	}

	public void setSentidoMarcha(SentidoMarcha sentidoMarcha) {
		this.sentidoMarcha = sentidoMarcha;
	}
	
	public void acelerar() {
		if (velocidad == 0 || velocidad < 120) {
			this.velocidad++;		
		} else {
			this.velocidad = 120;
		}		
	}
	
	public void frenar() {
		if (velocidad == 0) {
			this.velocidad = 0;
		} else {
			this.velocidad--;
		}
	}
	
	public void detener() {
		this.velocidad = 0;		
	}
	
	public void girarIzquierda() {
//		if (this.orientacion == 315) {
//			this.orientacion = 0;
//		} else {
//			this.orientacion += 45;
//		}
		//Esta forma es como se tiene que hacer para que sea ciclido. 
		this.orientacion = (this.orientacion - 45) % 360;
	}
	
	public void girarDerecha() {
//		if (this.orientacion == 0) {
//			this.orientacion = 315;
//		} else {
//			this.orientacion -= 45;
//		}
		//Esta forma es como se tiene que hacer para que sea ciclido y nunca sea negativo.
		orientacion = (360 + orientacion - 45) % 360;
	}
	
	/**
	 * Vamos a modificar lo que pide el ejercicio.
	 * El coche va a avanzar tantas casillas como indique su velocidad.
	 */
	
	public void avanzar() {
		int numeroCasillas;
		if (this.velocidad == 0) {			
			System.out.println("El coche no se puede mover porque no tiene velocidad.");
		} else if (this.litrosCombustible == 0) {
			System.out.println("El coche no se puede mover porque no tiene combustible.");
		} else {
			switch (this.sentidoMarcha) {
			case SentidoMarcha.ADELANTE:				
				numeroCasillas = this.velocidad;				
				if (this.orientacion == 0) {
					if (this.columna < 100) {
						if (this.columna + numeroCasillas <= 100) {
							this.columna += numeroCasillas;
							this.litrosCombustible -= numeroCasillas;
						} else
							this.columna = 100;
					}
				} else if (this.orientacion == 45) {
					if (this.columna < 100) {
						if (this.columna + numeroCasillas <= 100) {
							this.columna += numeroCasillas;
							this.litrosCombustible -= numeroCasillas;
						} else
							this.columna = 100;
					}
					if (this.fila > 0) {
						if (this.fila - numeroCasillas >= 0) {
							this.fila -= numeroCasillas;
							this.litrosCombustible -= numeroCasillas;
						} else
							this.fila = 0;
					} 
				} else if (this.orientacion == 90) {
					if (this.fila > 0) {
						if (this.fila - numeroCasillas >= 0) {
							this.fila -= numeroCasillas;
							this.litrosCombustible -= numeroCasillas;
						} else
							this.fila = 0;
					} 
				} else if (this.orientacion == 135) {
					if (this.columna > 0) {
						if (this.columna - numeroCasillas >= 0) {
							this.columna -= numeroCasillas;
							this.litrosCombustible -= numeroCasillas;
						} else
							this.columna = 0;
					}
					if (this.fila > 0) {
						if (this.fila - numeroCasillas >= 0) {
							this.fila -= numeroCasillas;
							this.litrosCombustible -= numeroCasillas;
						} else
							this.fila = 0;
					} 
				} else if (this.orientacion == 180) {
					if (this.columna > 0) {
						if (this.columna - numeroCasillas >= 0) {
							this.columna -= numeroCasillas;
							this.litrosCombustible -= numeroCasillas;
						} else
							this.columna = 0;
					}
				} else if (this.orientacion == 225) {
					if (this.columna > 0) {
						if (this.columna - numeroCasillas >= 0) {
							this.columna -= numeroCasillas;
							this.litrosCombustible -= numeroCasillas;
						} else
							this.columna = 0;
					}
					if (this.fila < 100) {
						if (this.fila + numeroCasillas <= 100) {
							this.fila += numeroCasillas;
							this.litrosCombustible -= numeroCasillas;
						} else
							this.fila = 100;
					} 
				} else if (this.orientacion == 270) {
					if (this.fila < 100) {
						if (this.fila + numeroCasillas <= 100) {
							this.fila += numeroCasillas;
							this.litrosCombustible -= numeroCasillas;
						} else
							this.fila = 100;
					} 
				} else {
					if (this.columna < 100) {
						if (this.columna + numeroCasillas <= 100) {
							this.columna += numeroCasillas;
							this.litrosCombustible -= numeroCasillas;
						} else
							this.columna = 100;
					}
					if (this.fila < 100) {
						if (this.fila + numeroCasillas <= 100) {
							this.fila += numeroCasillas;
							this.litrosCombustible -= numeroCasillas;
						} else
							this.fila = 100;
					} 
				}
				break;
			case SentidoMarcha.ATRAS:
				numeroCasillas = this.velocidad;				
				if (this.orientacion == 180) {
					if (this.columna < 100) {
						if (this.columna + numeroCasillas <= 100) {
							this.columna += numeroCasillas;
							this.litrosCombustible -= numeroCasillas;
						} else
							this.columna = 100;
					}
				} else if (this.orientacion == 225) {
					if (this.columna < 100) {
						if (this.columna + numeroCasillas <= 100) {
							this.columna += numeroCasillas;
							this.litrosCombustible -= numeroCasillas;
						} else
							this.columna = 100;
					}
					if (this.fila > 0) {
						if (this.fila - numeroCasillas >= 0) {
							this.fila -= numeroCasillas;
							this.litrosCombustible -= numeroCasillas;
						} else
							this.fila = 0;
					} 
				} else if (this.orientacion == 270) {
					if (this.fila > 0) {
						if (this.fila - numeroCasillas >= 0) {
							this.fila -= numeroCasillas;
							this.litrosCombustible -= numeroCasillas;
						} else
							this.fila = 0;
					} 
				} else if (this.orientacion == 315) {
					if (this.columna > 0) {
						if (this.columna - numeroCasillas >= 0) {
							this.columna -= numeroCasillas;
							this.litrosCombustible -= numeroCasillas;
						} else
							this.columna = 0;
					}
					if (this.fila > 0) {
						if (this.fila - numeroCasillas >= 0) {
							this.fila -= numeroCasillas;
							this.litrosCombustible -= numeroCasillas;
						} else
							this.fila = 0;
					} 
				} else if (this.orientacion == 0) {
					if (this.columna > 0) {
						if (this.columna - numeroCasillas >= 0) {
							this.columna -= numeroCasillas;
							this.litrosCombustible -= numeroCasillas;
						} else
							this.columna = 0;
					}
				} else if (this.orientacion == 45) {
					if (this.columna > 0) {
						if (this.columna - numeroCasillas >= 0) {
							this.columna -= numeroCasillas;
							this.litrosCombustible -= numeroCasillas;
						} else
							this.columna = 0;
					}
					if (this.fila < 100) {
						if (this.fila + numeroCasillas <= 100) {
							this.fila += numeroCasillas;
							this.litrosCombustible -= numeroCasillas;
						} else
							this.fila = 100;
					} 
				} else if (this.orientacion == 90) {
					if (this.fila < 100) {
						if (this.fila + numeroCasillas <= 100) {
							this.fila += numeroCasillas;
							this.litrosCombustible -= numeroCasillas;
						} else
							this.fila = 100;
					} 
				} else {
					if (this.columna < 100) {
						if (this.columna + numeroCasillas <= 100) {
							this.columna += numeroCasillas;
							this.litrosCombustible -= numeroCasillas;
						} else
							this.columna = 100;
					}
					if (this.fila < 100) {
						if (this.fila + numeroCasillas <= 100) {
							this.fila += numeroCasillas;
							this.litrosCombustible -= numeroCasillas;
						} else
							this.fila = 100;
					} 
				}
				break;		
			}			
		}		
	}	
	
	public String toString() {
		return String.format("Coche [litrosCombustible = %d, fila = %d, columna = %d, orientacion = %d, sentidoMarcha = %s, velocidad = %d]\n", litrosCombustible,
				fila, columna, orientacion, sentidoMarcha, velocidad);
	}
}
