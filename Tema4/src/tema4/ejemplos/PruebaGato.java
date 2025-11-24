package tema4.ejemplos;

/**
 * Clase que sirve para probar la clase gato.
 */

public class PruebaGato {

	public static void main(String[] args) {
		Gato g1, g2;
		
		g1 = new Gato("Garfield", "naranja", "corriente");
		
		g2 = new Gato("Silvestre", "tuxedo", "corriente");
		
		System.out.println(g1);
		System.out.println(g2);
		
		g1.setPeso(8800);
		g2.setPeso(6600);
		
		System.out.println(g1);
		System.out.println(g2);
		
		g1.setSexo(Sexo.MACHO);
		g2.setSexo(Sexo.MACHO);
		
		System.out.println(g1);
		System.out.println(g2);
		
		System.out.println("El sexo de los gatos: ");
		System.out.println("g1: " + g1.getSexo());
		System.out.println("g2: " + g2.getSexo());
		
		
		System.out.println("Echándole de comer al gato...");
		g1.comer(1000);
		g1.setPeso(10);
		System.out.println("Haciendo ejercicio....");
		g1.correr(180);
		System.out.println(g1);
		
		g1.maullar();
		g1.saludar();
	}

}
