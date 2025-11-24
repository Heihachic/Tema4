package tema4.coche;

public class MainCoche {

	public static void main(String[] args) {
		// Crea un coche con 100 litros de combustible y lo ubica en la fila 2 y la columna 3
		Coche c1 = new Coche(100, 2, 3);
		
		// Muestra el coche como String
		System.out.println(c1);
		
		// Acelera el coche dos veces (+2 Km/h)
		c1.acelerar();
		c1.acelerar();
		
		// Ajusta la orientación hacia el sur
		c1.setOrientacion(270);
		
		// Ajusta el sentido de la marcha hacia ATRÁS
		c1.setSentidoMarcha(SentidoMarcha.ATRAS);
		
		// Avanza, retrocediendo de (2, 3) a la casilla (0, 3)
		c1.avanzar();
		
		// Muestra el coche como String
		System.out.println(c1);
		
		// Oriento al coche hacia la Izquierda y le cambio el sentido de la marcha hacia adelante.
		c1.setOrientacion(180);
		c1.setSentidoMarcha(SentidoMarcha.ADELANTE);
		
		// Avanza hasta la esquina superios izquierda del tablero de 100 X 100, hasta la posición (0, 0).
		c1.acelerar();
		c1.avanzar();
		
		// Muestra el coche como String
		System.out.println(c1);
		
		// Si intento seguir avanzando hacia la orientación 135, no debe dejarme porque estoy en el extremo izquierdo del tablero (0, 0).
		c1.setOrientacion(135);
		c1.avanzar();
		System.out.println(c1);
		
		// Voy a detener el coche y voy a intentar avanzar después con el.
		c1.detener();
		c1.avanzar();
		System.out.println(c1);
		
		// Se acelera el coche hasta 5Km/h.
		c1.acelerar();
		c1.acelerar();
		c1.acelerar();
		c1.acelerar();
		c1.acelerar();
		
		// Se avanza hasta la casilla (10, 20)
		c1.setOrientacion(315);
		c1.setSentidoMarcha(SentidoMarcha.ADELANTE);
		c1.avanzar();
		c1.avanzar();
		c1.setOrientacion(0);
		c1.avanzar();
		c1.avanzar();
		System.out.println(c1);
		
		// Cambio el sentido de la marcha hacia ATRAS y voy hasta la casilla (25, 50)
		c1.setSentidoMarcha(SentidoMarcha.ATRAS);
		c1.setOrientacion(135);
		c1.avanzar();
		c1.avanzar();
		c1.avanzar();
		c1.setOrientacion(180);
		c1.avanzar();
		c1.avanzar();
		c1.avanzar();
		c1.detener();
		System.out.println(c1);
	}

}
