package tema4.monedero;

/**
 * Crea una clase Monedero que funcione de manera inmutable, es decir, se podrán realizar
 * operaciones con monederos pero su estado, una vez creado, permanecerá invariable.
 * La clase solo tendrá un constructor que permitirá indicar la cantidad de euros que
 * contiene. Esta propiedad debe ser final para impedir su modificación.
 * Un monedero permitirá realizar las siguientes operaciones:
 *     getCantidad(): devuelve la cantidad de euros que contiene el monedero.
 *     sumar(otroMonedero): devuelve un nuevo monedero añadiendo a su contenido la
 *     cantidad del otroMonedero.
 *     restar(otroMonedero): devuelve un nuevo monedero restando de su contenido la
 *     cantidad del otroMonedero.
 *     vaciar(): devuelve un nuevo monedero vacío.
 *     toString(): devuelve una cadena con el formato "X euros".
 */

public class Monedero {
	
    private final int cantidad;

    public Monedero(int cantidad) {
        this.cantidad = cantidad;
    }

    public int getCantidad() {
        return cantidad;
    }
    
    public Monedero sumar(Monedero otroMonedero) {
        return new Monedero(this.cantidad + otroMonedero.getCantidad());
    }
    
    public Monedero restar(Monedero otroMonedero) {
        return new Monedero(this.cantidad - otroMonedero.getCantidad());
    }
    
    public Monedero vaciar() {
        return new Monedero(0);
    }    

    public String toString() {
        return String.format("%d euros", cantidad);
    }
	
}
