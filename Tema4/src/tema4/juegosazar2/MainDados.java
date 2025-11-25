package tema4.juegosazar2;

public class MainDados {

	public static void main(String[] args) {
		// Se crean las dos parejas de dados
		Dados dados1 = new Dados("Pareja 1");
		Dados dados2 = new Dados("Pareja 2");
		System.out.println(dados1);
		System.out.println(dados2);
		
		// Se lanzan las dos parejas de dados
		dados1.lanzar();
		dados2.lanzar();
		
		// Se comprueban las puntuaciones
		dados1.comprobarPuntuacion(dados2.getPuntuacion());
		
		
		

	}

}
