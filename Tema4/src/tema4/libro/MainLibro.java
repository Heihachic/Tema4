package tema4.libro;

/**
 * Clase main para probar la clase Libro.
 */

public class MainLibro {

	public static void main(String[] args) {
		// Declarando Objetos.
		Libro libro = new Libro("El Quijote", "Miguel de Cervantes", 500, "978-84-376-0495-8", 10);
		
		// Usando métodos.
		System.out.println(libro);
		
		libro.prestar();
		
		System.out.println("Hay disponibles " + libro.getEjemplaresDisponibles() + " libros de " + libro.getTitulo());
		
		libro.devolver();
		
		System.out.println("Hay disponibles " + libro.getEjemplaresDisponibles() + " libros de " + libro.getTitulo());

	}

}
