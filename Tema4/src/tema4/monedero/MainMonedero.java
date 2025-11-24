package tema4.monedero;

public class MainMonedero {

	public static void main(String[] args) {
		Monedero monedero1 = new Monedero(10);
        Monedero monedero2 = new Monedero(5);

        // Operaciones sin modificar los monederos originales
        Monedero suma = monedero1.sumar(monedero2);
        Monedero resta = monedero1.restar(monedero2);
        Monedero vacio = monedero1.vaciar();

        System.out.println("Monedero 1: " + monedero1);
        System.out.println("Monedero 2: " + monedero2);
        System.out.println("Suma: " + suma);
        System.out.println("Resta: " + resta);
        System.out.println("Vacio: " + vacio);
        
	}

}
