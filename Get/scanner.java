import java.util.Scanner;

public class scanner {
    public static void main(String[] args) {        
        Scanner entrada = new Scanner(System.in);

        System.out.print("Introduzca la cantidad de articulos: ");
        double cant = entrada.nextDouble();

        System.out.print("Introduzca el precio: ");
        double price = entrada.nextDouble();

      
        Facturar  miFactura = new Facturar (cant, price);
        double totalConIva = miFactura.calcularventa();
        double subtotal = cant * price;
        System.out.println("Subtotal: " + subtotal);
        System.out.println("Total con IVA (13%): " + totalConIva);

       
        Descuento miDescuento = new Descuento(cant, price);
        double descuentoAplicado = miDescuento.getDescuento();
        System.out.println("Descuento aplicado: " + descuentoAplicado);
        
        
        double totalApagar = subtotal - descuentoAplicado + (subtotal * 0.13);
        System.out.println("El total a pagar (con descuento e IVA) es: " + totalApagar);
        entrada.close();
    }
}
