package tema4.jarra;

/**
 * Clase para probar la clase jarra y poder operar con ella.
 */

public class MainJarra {

	public static void main(String[] args) {
		int litrosNoVertidos;
		int litrosTraspasados;
		int litrosSobrantes;
		// Crea una primera jarra de 5 litros vacía.
		Jarra jarra = new Jarra(5);
		System.out.println(jarra + "\n");
		
		// Llena la primera jarra.
		jarra.llenar();
		System.out.println(jarra + "\n");
		
		// Intenta verter 7 litros de la primera jarra.
		litrosNoVertidos = jarra.verter(7);
		System.out.println("Se han vertido todos los litros menos " + litrosNoVertidos+ "\n");
		
		// Crea otra segunda jarra de 3 litros vacía.
		Jarra otraJarra = new Jarra(3);
		System.out.println(otraJarra + "\n");
		
		// Vuelve a llenar la primera jarra.
		jarra.llenar();
		System.out.println(jarra + "\n");
		
		// Traspasa 2 litros de la primera jarra a la segunda.
		litrosTraspasados = jarra.traspasar(otraJarra, 2);
		System.out.println("Se han traspasado " + litrosTraspasados + " litros.\n");
		
		// Comprueba que la primera jarra tiene 3 litros.
		System.out.println("La primera jarra tiene " + jarra.getContenidoActual() + " litros.\n");
		
		// Comprueba que la segunda jarra tiene 2 litros.
		System.out.println("La segunda jarra tiene " + otraJarra.getContenidoActual() + " litros.\n");
		
		// Verter 5 litros de la primera jarra.
		litrosNoVertidos = jarra.verter(5);
		System.out.println("No se han podido verter " + litrosNoVertidos + " litros.\n");
		
		// Se rellena con 7 litros la primera jarra.
		litrosSobrantes = jarra.rellenar(7);
		System.out.println("Se ha rellenado completamente la primera jarra y han sobrado " + litrosSobrantes + " litros.\n");
		
		// Se vacía la Segunda jarra.
		otraJarra.vaciar();
		System.out.println(otraJarra + "\n");
		
		// Se traspasan 5 litros de la primera jarra a la segunda jarra.
		litrosTraspasados = jarra.traspasar(otraJarra, 5);
		System.out.println("Se han podido traspasar " + litrosTraspasados + " litros.\n");
	}

}
