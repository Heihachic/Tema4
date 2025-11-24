package tema4.libro;

/**
 * Clase para simular la funcionalidad de un libro.
 */

public class Libro {
	private String titulo;
	private String autor;
	private int numeroPaginas;
	private String isbn;
	private int ejemplaresExistentes;
	private int ejemplaresPrestados;
	private int ejemplaresDisponibles;
	
	// Constructor.
	
	public Libro(String titulo, String autor, int numeroPaginas, String isbn, int ejemplaresExistentes) {
		this.titulo = titulo;
		this.autor = autor;
		this.numeroPaginas = numeroPaginas;
		this.isbn = isbn;
		this.ejemplaresExistentes = ejemplaresExistentes;
		this.ejemplaresPrestados = 0;
		this.ejemplaresDisponibles = ejemplaresExistentes - ejemplaresPrestados;
	}
	
	// Getters y Setters.
	
	public String getTitulo() {
		return this.titulo;
	}
	
	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}
	
	public String getAutor() {
		return this.autor;
	}

	public void setAutor(String autor) {
		this.autor = autor;
	}
	
	public int getNumeroPaginas() {
		return this.numeroPaginas;
	}
	
	public void setNumeroPaginas(int numeroPaginas) {
		this.numeroPaginas = numeroPaginas;
	}
	
	public String getIsbn() {
		return this.isbn;
	}
	
	public void setIsbn(String isbn) {
		this.isbn = isbn;
	}
	
	public int getEjemplaresExistentes() {
		return this.ejemplaresExistentes;
	}
	
	public void setEjemplaresExistentes(int ejemplaresExistentes) {
		this.ejemplaresExistentes = ejemplaresExistentes;
	}
	
	public int getEjemplaresPrestados() {
		return this.ejemplaresPrestados;
	}
	
	public void setEjemplaresPrestados(int ejemplaresPrestados) {
		this.ejemplaresPrestados = ejemplaresPrestados;
	}
	
	// Métodos.
	
	public int getEjemplaresDisponibles() {
		this.ejemplaresDisponibles = this.ejemplaresExistentes - this.ejemplaresPrestados;
		return ejemplaresDisponibles;		
	}
	
	public void prestar() {
		if (ejemplaresDisponibles <= 0) {
			System.out.println("ERROR, no quedan ejemplares para prestar de " + titulo);
		} else {
			this.ejemplaresPrestados += 1;
			this.ejemplaresDisponibles -= 1;
			System.out.println("Se ha prestado un ejemplar de " + titulo + ". Quedan " +
			ejemplaresDisponibles + " para prestar.");
		}
	}
	
	public void devolver() {
		if (ejemplaresPrestados <= 0) {
			System.out.println("ERROR, no quedan ejemplares para devolver de " + titulo);
		} else {
			this.ejemplaresPrestados -= 1;
			this.ejemplaresDisponibles += 1;
			System.out.println("Se ha devuelto un ejemplar de " + titulo + ". Quedan " + 
			ejemplaresPrestados + " para devolver.");
		}
	}
	
	// Método toString
	
	public String toString() {
		return "Libro: Título: " + titulo + " Autor: " + autor + " Número de páginas: " + numeroPaginas + 
			" Código del libro: " + isbn + " Ejemplares Existentes: " + ejemplaresExistentes + " Ejemplares Prestados: " + 
				ejemplaresPrestados + " Ejemplares Disponibles: " + ejemplaresDisponibles;
				
				
	}
}
