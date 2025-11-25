package tema4.juegosazar;


public class MainDado {

	public static void main(String[] args) {
		// Se crea un dado
		Dado dado = new Dado();
		System.out.println(dado);
		
		// Se lanza el dado
		System.out.println(dado.lanzar());
		
		// Se vuelve a lanzar
		System.out.println(dado.lanzar());
		
		// Se mira que cara esta hacia arriba
		System.out.println(dado.getNumeroCara());

	}

}
